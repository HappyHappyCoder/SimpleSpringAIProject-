# SimpleSpringAIProject

一个基于 **Spring Boot + Spring AI** 的极简聊天接口项目。

## 这个项目现在包含什么

- Spring Boot Web REST API
- Spring AI OpenAI ChatClient
- 参数校验
- 基础 Actuator 健康检查
- Git 版本管理准备

## 技术栈

- Java 21
- Spring Boot 3.5.3
- Spring AI 1.1.7
- Maven

## 项目结构

```text
src/main/java/com/marve/simplespringaiproject
├── SimpleSpringAiProjectApplication.java
├── api
│   ├── ChatRequest.java
│   └── ChatResponse.java
├── controller
│   └── ChatController.java
└── service
    └── ChatService.java
```

## 本地运行前准备

1. 安装 Java 21
2. 配置 OpenAI API Key
   - Windows PowerShell:
     ```powershell
     setx OPENAI_API_KEY "你的APIKey"
     ```
   - 或者临时设置当前终端：
     ```powershell
     $env:OPENAI_API_KEY="你的APIKey"
     ```
3. 如需修改模型，可设置：
   - `OPENAI_MODEL`

## 运行项目

在项目根目录执行：

```bash
./mvnw.cmd spring-boot:run
```

如果你已经安装了 Maven，也可以：

```bash
mvn spring-boot:run
```

## 调用示例

### 请求

```bash
curl -X POST http://localhost:8080/api/chat \
  -H "Content-Type: application/json" \
  -d "{\"message\":\"你好，帮我介绍一下你自己\"}"
```

### 响应

```json
{
  "reply": "...模型返回的内容..."
}
```

## 接口说明

### `POST /api/chat`

请求体：

```json
{
  "message": "你好"
}
```

返回：

```json
{
  "reply": "..."
}
```

## Git 操作建议

初始化后可执行：

```bash
git status
git add .
git commit -m "feat: bootstrap Spring AI project"
```

然后再把远程仓库地址加到 `origin`，执行 `git push -u origin main`。

## 备注

如果没有配置 `OPENAI_API_KEY`，调用聊天接口时会得到友好的提示错误，不会直接让应用崩溃。
