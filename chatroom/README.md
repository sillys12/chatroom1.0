## 公共聊天室（Jakarta Servlet 6 示例）

一个基于 Jakarta Servlet/JSP 的简易聊天室示例，支持登录校验、在线用户列表、系统提示消息以及 30 分钟未活跃自动清理。

### 技术栈
- Java 17、Maven 构建
- Jakarta Servlet 6 / JSP
- 线程安全的内存数据结构：`ConcurrentHashMap`、`CopyOnWriteArrayList`
- 简易前端：JSP + 原生 JS + CSS

### 核心功能
- **登录校验**：用户名必填且需唯一，使用 Session 记录登录状态（`LoginServlet`）。
- **消息发送/展示**：支持用户消息与系统消息（加入/离开/超时），内存队列保存（`ChatRoomManager`、`ChatServlet`）。
- **在线用户管理**：展示在线人数与列表，自动更新活跃时间；30 分钟未活跃自动移除。
- **字符编码过滤器**：全局 UTF-8 处理（`filter` 与 `web.xml` 配置）。

### 目录结构
- `src/main/java/org/example/chatroom/`：核心业务类与 Servlet。
- `src/main/webapp/`：`login.jsp`、`chat.jsp`、样式与脚本。
- `pom.xml`：项目依赖与打包配置（WAR）。

### 运行前准备
- JDK 17+
- Maven 3.9+
- 支持 Jakarta Servlet 6 的容器（推荐 Tomcat 10.1+）

### 本地构建与部署
1) 安装依赖并打包：
```bash
mvn clean package -DskipTests
```
2) 将生成的 `target/chatroom-1.0-SNAPSHOT.war` 部署到 Servlet 容器（如 Tomcat 的 `webapps` 目录），或使用 IDE 内嵌容器运行。

### 使用说明
- 访问 `/login`（已在 `web.xml` 设为欢迎页），输入唯一用户名进入聊天室。
- 聊天页 `/chat`：
  - 左侧展示在线用户与人数，右侧展示消息列表。
  - 输入框发送消息，系统会在用户加入、离开、超时清理时推送提示。
  - 未活跃 30 分钟会被自动踢出（`ChatRoomManager#cleanupInactiveUsers`），刷新页可同步状态。

### 数据与会话
- 所有聊天数据与在线用户信息存储在内存中，重启后会清空。
- Session 超时时间 30 分钟，可在 `web.xml` 修改。

### 常见问题
- **中文乱码**：已配置全局 UTF-8 过滤器，若仍有问题，请检查容器默认编码。
- **容器版本不兼容**：需支持 Jakarta Servlet 6（确保容器为 Tomcat 10.1+ 或等效版本）。


