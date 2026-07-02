# 故障排查案例

## 案例：预约服务 Feign 调用患者服务返回 401 Unauthorized

### 现象

创建预约时，日志报错：

```
feign.FeignException$Unauthorized: [401 Unauthorized] during [GET] to [http://medical-patient/api/patients/1]
```

预约记录中 `patientName` 为空，但数据库插入成功。

### 环境

- Gateway: 8080（已配置 JWT 全局过滤器）
- medical-patient: 8082
- medical-appointment: 8084
- 通过 Gateway 访问 `/api/patients/1` 正常，Feign 直连失败

### 排查过程

1. **确认 Feign 调用路径**

   查看 `PatientClient` 配置：
   ```java
   @FeignClient(name = "medical-patient")
   public interface PatientClient {
       @GetMapping("/api/patients/{id}")
       Result<Map<String, Object>> getPatient(@PathVariable("id") Long id);
   }
   ```
   Feign 通过 Nacos 发现 `medical-patient` 并直连 8082 端口，**不经过 Gateway**。

2. **检查 Gateway JWT 过滤器**

   Gateway 的 `JwtAuthFilter` 仅作用于 Gateway 路由，不影响服务间内部调用。问题不在 Gateway。

3. **检查服务是否注册了安全拦截**

   初期误以为 patient 服务也需要 JWT。实际上 patient 服务未配置 Spring Security，401 来自 **Gateway 被误配为 Feign 目标** 或 **Nacos 返回了错误的实例**。

4. **根因定位：Nacos 服务实例混乱**

   使用 `curl http://127.0.0.1:8848/nacos/v1/ns/instance/list?serviceName=medical-patient` 发现：
   - 注册了 2 个实例：8082（正确）和 8080（Gateway 误注册为 medical-patient）

   原因：某次启动时 Gateway 的 `spring.application.name` 被临时改为 `medical-patient`，导致错误实例残留。

### 解决方案

1. 在 Nacos 控制台删除 `medical-patient` 下的错误实例（8080 端口）
2. 确认各服务 `spring.application.name` 唯一且与 Feign `@FeignClient(name=...)` 一致
3. 重启 medical-patient 和 medical-appointment

### 验证

```bash
# 服务间调用恢复正常
curl -X POST http://localhost:8080/api/appointments \
  -H "Authorization: Bearer <token>" \
  -H "Content-Type: application/json" \
  -d '{"patientId":1,"doctorId":1,"scheduleId":1,"appointmentTime":"2024-06-01T10:00:00"}'

# 响应中 patientName=张三, doctorName=张医生
```

### 经验总结

| 检查项 | 说明 |
|--------|------|
| Feign 服务名 | 必须与 `spring.application.name` 完全一致 |
| Nacos 实例 | 定期检查是否有错误端口/错误服务名的实例 |
| 内部调用 | Feign 直连微服务，不携带 Gateway JWT，被调服务不应要求 Token |
| 调试工具 | Nacos 控制台 → 服务管理 → 实例列表 |

### 相关配置参考

Gateway 白名单（无需 Token）：
```java
path.startsWith("/api/auth/login") || path.startsWith("/api/auth/register")
```

Feign + LoadBalancer 依赖：
```xml
<dependency>
    <groupId>org.springframework.cloud</groupId>
    <artifactId>spring-cloud-starter-loadbalancer</artifactId>
</dependency>
```
