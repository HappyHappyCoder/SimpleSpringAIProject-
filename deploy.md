# 部署文档

本文档说明如何在 Windows 环境下部署 `SimpleSpringAIProject`。

## 1. 部署前提

- Windows 10/11
- Java 21
- Git
- 一个可用的 OpenAI API Key
- 允许访问 OpenAI 接口的网络环境

## 2. 获取代码

如果远程仓库已经配置完成，可以直接拉取：

```bash
git clone git@github.com:HappyHappyCoder/SimpleSpringAIProject-.git
cd SimpleSpringAIProject-
```

如果是本地已有项目，则进入项目目录即可。

## 3. 配置运行环境

建议使用环境变量，不要把密钥直接写入仓库。

### PowerShell

```powershell
$env:OPENAI_API_KEY="你的APIKey"
$env:OPENAI_MODEL="gpt-4o-mini"
$env:OPENAI_TEMPERATURE="0.7"
```

### CMD

```bat
set OPENAI_API_KEY=你的APIKey
set OPENAI_MODEL=gpt-4o-mini
set OPENAI_TEMPERATURE=0.7
```

### 可选说明

- `OPENAI_MODEL`：默认模型，未配置时使用 `gpt-4o-mini`
- `OPENAI_TEMPERATURE`：输出随机性，默认 `0.7`

## 4. 打包项目

使用 Maven Wrapper 执行打包：

```bash
./mvnw.cmd clean package -DskipTests
```

打包完成后，生成的 JAR 通常位于：

```text
target/SimpleSpringAIProject-0.0.1-SNAPSHOT.jar
```

## 5. 启动应用

### 方式一：直接运行 JAR

```bash
java -jar target/SimpleSpringAIProject-0.0.1-SNAPSHOT.jar
```

### 方式二：开发模式运行

```bash
./mvnw.cmd spring-boot:run
```

## 6. 健康检查

启动后访问：

```bash
http://localhost:8080/actuator/health
```

如果返回 `UP`，说明应用已正常启动。

## 7. 调用聊天接口

### 请求示例

```bash
curl -X POST http://localhost:8080/api/chat ^
  -H "Content-Type: application/json" ^
  -d "{\"message\":\"你好，Nova\"}"
```

### 返回示例

```json
{
  "reply": "..."
}
```

## 8. 常见问题

### 8.1 没有配置 API Key

如果没有设置 `OPENAI_API_KEY`，接口会返回：

```json
{
  "error": "请先配置 OPENAI_API_KEY 或 spring.ai.openai.api-key，然后再调用 /api/chat"
}
```

### 8.2 无法连接 OpenAI

请检查：

- 网络是否可访问外网
- API Key 是否有效
- 所选模型是否可用

### 8.3 端口被占用

默认端口是 `8080`。如果被占用，可以在 `application.properties` 中修改：

```properties
server.port=8081
```

## 9. 生产部署建议

- 使用独立的环境变量或系统服务保存密钥
- 在反向代理后面运行 Spring Boot 应用
- 给应用加上监控、日志收集与健康检查
- 如果后续接入数据库或缓存，请将连接信息与密钥统一外置

## 10. 验证清单

部署后建议依次确认：

1. `GET /actuator/health` 返回 `UP`
2. `POST /api/chat` 能正常返回内容
3. 日志中没有明显的启动错误
4. API Key 未泄漏到代码仓库
