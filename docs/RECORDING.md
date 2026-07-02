# 录屏演示顺序（对应作业 10 条考核点）

建议总时长 25~35 分钟，按以下顺序录制。

## 0. 启动前准备

1. MySQL 已运行，`medical_cloud` 库已初始化（`sql/init.sql`）
2. Redis 运行在 `127.0.0.1:6379`
3. Nacos 运行在 `127.0.0.1:8848`（账号/密码默认 `nacos/nacos`）
4. 各服务 `application-local.yml` 已配置 MySQL 密码
5. Nacos 配置中心创建 `medical-appointment.yaml`：
   ```yaml
   appointment:
     max-daily: 100
   ```

## 1. 注册中心（考核点 6）

1. 依次启动：auth → patient → doctor → pharmacy → appointment → record → gateway
2. 打开 http://127.0.0.1:8848/nacos → 服务管理 → 服务列表
3. 展示 7 个服务 ONLINE
4. 停止 patient 服务，刷新列表展示注销；再启动展示重新注册

## 2. 登录认证（考核点 5）

1. 无 Token 访问 `GET http://localhost:8080/api/patients/1` → 401
2. `POST http://localhost:8080/api/auth/login` body: `{"username":"admin","password":"123456"}`
3. 复制 token，带 `Authorization: Bearer xxx` 再访问 → 200

## 3. API 文档 + 网关（考核点 1、8）

1. 打开 http://localhost:8080/doc.html
2. 展开各模块，说明接口总数 ≥ 50
3. 在 Swagger 中配置 Authorize（Bearer token）
4. 演示患者 CRUD：创建 → 查询 → 修改 → 删除
5. 强调：所有请求只走 8080 网关，不直接访问 8082 等端口

## 4. Redis 缓存（考核点 2）

1. 第一次 `GET /api/patients/1`
2. 第二次同样请求（说明命中缓存）
3. Redis CLI：`keys *patient*` 或 `keys medical*`
4. 更新患者后再次查询，说明缓存失效

## 5. 远程调用 Feign（考核点 7）

1. `POST /api/appointments` 创建预约
2. 展示 appointment 服务日志中的 Feign 调用
3. 展示 patient/doctor 服务收到请求
4. （可选）停止 patient 服务后再创建预约 → 友好错误

## 6. 配置中心（考核点 9）

1. Nacos 配置管理 → 修改 `appointment.max-daily` 从 100 改为 1
2. 发布配置，**不重启服务**
3. 连续创建 2 个预约，第 2 个应被拒绝
4. 改回 100 后恢复正常

## 7. 单元测试（考核点 3）

1. IDEA 右键 `medical-auth/src/test` → Run Tests
2. 或终端：`mvn test -pl medical-auth,medical-patient,medical-appointment`
3. 展示 BUILD SUCCESS

## 8. Git / GitHub（考核点 4）

1. 展示 `git log --oneline`
2. 浏览器打开 https://github.com/bbb/medical-cloud
3. 展示 commit 历史
4. 演示一次小改动 → commit → push

## 9. 开发困难与解决（考核点 10）

参考 `docs/troubleshooting.md`，口述 Feign 404 或 Redis 缓存不生效的排查过程。

## Windows 无 Docker 启动 Redis / Nacos

### Redis（任选其一）

- 安装 [Memurai](https://www.memurai.com/) 或使用 WSL 中的 Redis
- 或下载 Windows 版 Redis 压缩包，运行 `redis-server.exe`

### Nacos

1. 下载 https://github.com/alibaba/nacos/releases （选 `nacos-server-2.x.zip`）
2. 解压到 `C:\tools\nacos`
3. 运行 `bin\startup.cmd -m standalone`
4. 控制台：http://127.0.0.1:8848/nacos
