# 医疗云平台 (Medical Cloud)

基于 Spring Boot 3 + Spring Cloud Alibaba 的微服务医疗管理系统。

## 技术栈

- Spring Boot 3.2.5
- Spring Cloud 2023.0.1
- Spring Cloud Alibaba 2023.0.1.0
- MyBatis-Plus 3.5.6
- Nacos（服务发现 + 配置中心）
- Redis（缓存）
- OpenFeign（服务间调用）
- Spring Cloud Gateway（API 网关）
- Knife4j（OpenAPI 文档）
- JWT 认证

## 模块说明

| 模块 | 端口 | 说明 |
|------|------|------|
| medical-gateway | 8080 | API 网关，JWT 校验，Knife4j 聚合文档 |
| medical-auth | 8081 | 用户认证、角色管理 |
| medical-patient | 8082 | 患者管理（Redis 缓存） |
| medical-doctor | 8083 | 医生、科室、排班（医生 Redis 缓存） |
| medical-appointment | 8084 | 预约管理（Feign + Nacos 动态配置） |
| medical-record | 8085 | 病历、诊断、处方（Feign） |
| medical-pharmacy | 8086 | 药品、库存（Redis 缓存） |
| medical-common | - | 公共组件 |

## 快速开始

### 1. 环境准备

- JDK 17+
- Maven 3.9+
- MySQL 8.0（本地安装）
- Docker（Redis + Nacos）

### 2. 启动基础设施

```bash
docker-compose up -d
```

### 3. 初始化数据库

```bash
mysql -u root -p < sql/init.sql
```

### 4. 配置本地密码

复制 `application-local.yml.example` 到各服务模块的 `src/main/resources/application-local.yml`：

```yaml
mysql:
  password: your_mysql_password_here
```

### 5. Nacos 配置（预约服务）

在 Nacos 控制台 (http://127.0.0.1:8848/nacos) 创建配置：

- **Data ID**: `medical-appointment.yaml`
- **Group**: `DEFAULT_GROUP`
- **内容**:
```yaml
appointment:
  max-daily: 100
```

修改后无需重启，`@RefreshScope` 自动生效。

### 6. 编译与启动

```bash
mvn clean compile -DskipTests
```

按顺序启动各服务（或使用 IDE 并行启动）：

1. medical-auth (8081)
2. medical-patient (8082)
3. medical-doctor (8083)
4. medical-pharmacy (8086)
5. medical-appointment (8084)
6. medical-record (8085)
7. medical-gateway (8080)

### 7. 访问 API 文档

- 聚合文档: http://localhost:8080/doc.html

### 8. 登录获取 Token

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"123456"}'
```

使用返回的 token 访问其他接口：

```bash
curl http://localhost:8080/api/patients/1 \
  -H "Authorization: Bearer <token>"
```

## 默认账号

| 用户名 | 密码 |
|--------|------|
| admin | 123456 |
| doctor1 | 123456 |

## API 统计

共 **67** 个 REST 接口，覆盖 12 个实体的 CRUD + 导出。

## 单元测试

```bash
mvn test -pl medical-auth,medical-patient,medical-appointment
```

## 项目结构

```
medical-cloud/
├── medical-common/       # 公共模块
├── medical-gateway/      # 网关
├── medical-auth/         # 认证服务
├── medical-patient/      # 患者服务
├── medical-doctor/       # 医生服务
├── medical-appointment/  # 预约服务
├── medical-record/       # 病历服务
├── medical-pharmacy/     # 药房服务
├── sql/init.sql          # 数据库脚本
├── docker-compose.yml    # Redis + Nacos
└── docs/troubleshooting.md
```

## 注意事项

- `application-local.yml` 已加入 `.gitignore`，请勿提交真实密码
- Feign 客户端名称必须与服务注册名一致（如 `medical-patient`）
- Gateway 白名单：`/api/auth/login`、`/api/auth/register`、`/doc.html`
