# SimpleSpringAIProject

一个基于 **Spring Boot + Spring AI** 的极简中文聊天接口项目，默认提供 Nova 风格的 AI 对话能力，适合做二次开发、课程演示或小型 AI 服务原型。

## 项目亮点

- Spring Boot 3.5.3 + Java 21
- Spring AI 1.1.7（OpenAI ChatClient）
- REST API：`POST /api/chat`
- 参数校验与统一错误返回
- Actuator 健康检查
- Windows 下可直接使用 Maven Wrapper 运行
- 已配置基础测试用例

## 技术栈

- Java 21
- Spring Boot 3.5.3
- Spring AI 1.1.7
- Maven Wrapper
- JUnit 5 / Spring Test

## 快速开始

### 1. 准备环境

- 安装 Java 21
- 准备一个可用的 OpenAI API Key
- 确认使用的是项目自带的 Maven Wrapper：`mvnw.cmd`

### 2. 配置环境变量

#### PowerShell

```powershell
$env:OPENAI_API_KEY="你的APIKey"
$env:OPENAI_MODEL="gpt-4o-mini"
$env:OPENAI_TEMPERATURE="0.7"
```

#### CMD

```bat
set OPENAI_API_KEY=你的APIKey
set OPENAI_MODEL=gpt-4o-mini
set OPENAI_TEMPERATURE=0.7
```

> 不配置 `OPENAI_API_KEY` 时，应用仍可启动，但调用 `/api/chat` 会返回友好的提示信息，而不会直接崩溃。

### 3. 启动应用

在项目根目录执行：

```bash
./mvnw.cmd spring-boot:run
```

### 4. 调用接口

#### 请求

```bash
curl -X POST http://localhost:8080/api/chat ^
  -H "Content-Type: application/json" ^
  -d "{\"message\":\"你好，Nova\"}"
```

#### 响应示例

```json
{
  "reply": "你好喵~ 我是 Nova，可以帮你写代码、解释概念、整理思路。"
}
```

## API 说明

### `POST /api/chat`

请求体：

```json
{
  "message": "你好"
}
```

返回体：

```json
{
  "reply": "..."
}
```

### 错误返回

如果没有配置 OpenAI Key，接口会返回：

```json
{
  "error": "请先配置 OPENAI_API_KEY 或 spring.ai.openai.api-key，然后再调用 /api/chat"
}
```

## 代码结构

```text
src/main/java/com/marve/simplespringaiproject
├── SimpleSpringAiProjectApplication.java
├── api
│   ├── ChatRequest.java
│   └── ChatResponse.java
├── controller
│   ├── ApiExceptionHandler.java
│   └── ChatController.java
└── service
    ├── ChatService.java
    └── OpenAiApiKeyMissingException.java
```

## 运行测试

```bash
./mvnw.cmd test
```

## 部署说明

更完整的部署步骤请查看：

- `deploy.md`

## Git 管理

本项目已按 Git 初始化，建议常规流程如下：

```bash
git status
git add .
git commit -m "feat: bootstrap Spring AI project"
```

## 备注

- 当前默认系统提示词已经设为 Nova 风格中文助手。
- 你可以通过 `application.properties` 中的 `app.chat.system-prompt` 自定义人设。
- 如果后续要接入别的模型，只需要调整 Spring AI 相关配置即可。
