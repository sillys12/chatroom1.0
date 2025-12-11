<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="org.example.chatroom.ChatMessage" %>
<%@ page import="org.example.chatroom.OnlineUser" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Collection" %>
<%
    String username = (String) session.getAttribute("username");
    List<ChatMessage> chatMessages = (List<ChatMessage>) request.getAttribute("chatMessages");
    Collection<OnlineUser> onlineUsers = (Collection<OnlineUser>) request.getAttribute("onlineUsers");
    Integer onlineUserCount = (Integer) request.getAttribute("onlineUserCount");
%>
<!DOCTYPE html>
<html>
<head>
    <title>公共聊天室</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="chat-body">
<div class="chat-container">
    <!-- 侧边栏 -->
    <div class="sidebar">
        <div class="sidebar-header">
            <h2>在线用户</h2>
            <div class="user-count">在线: <%= onlineUserCount %> 人</div>
        </div>

        <div class="user-list">
            <% for (OnlineUser user : onlineUsers) { %>
            <div class="user-item">
                <div class="user-avatar"><%= user.getUsername().charAt(0) %></div>
                <div class="user-name"><%= user.getUsername() %></div>
            </div>
            <% } %>
        </div>

        <div class="logout-section">
            <a href="chat?action=logout" class="logout-btn">退出聊天室</a>
        </div>
    </div>

    <!-- 主聊天区域 -->
    <div class="chat-area">
        <div class="chat-header">
            <div class="chat-title">公共聊天室 - 欢迎 <%= username %></div>
            <div class="refresh-info">
                <%-- 添加手动刷新按钮 --%>
                <a href="chat" style="color: #4a6ee0; text-decoration: none;">刷新页面</a>
            </div>
        </div>

        <div class="messages-container" id="messagesContainer">
            <% for (ChatMessage message : chatMessages) { %>
            <div class="message <%= message.isSystemMessage() ? "system-message" :
                                          message.getUsername().equals(username) ? "own" : "other" %>">
                <% if (!message.isSystemMessage()) { %>
                <div class="message-header">
                    <span class="message-sender"><%= message.getUsername() %></span>
                    <span class="message-time"><%= message.getFormattedTime() %></span>
                </div>
                <% } %>
                <div class="message-content"><%= message.getMessage() %></div>
            </div>
            <% } %>
        </div>

        <div class="input-area">
            <form action="chat" method="post" class="message-form">
                <input type="hidden" name="action" value="send">
                <input type="text" name="message" placeholder="输入消息..." autocomplete="off" required
                       id="messageInput" autofocus>
                <button type="submit">发送</button>
            </form>
        </div>
    </div>
</div>

<%-- 添加JavaScript确保消息容器滚动到底部 --%>
<script>
    // 页面加载后滚动到最新消息
    window.onload = function() {
        var messagesContainer = document.getElementById('messagesContainer');
        if (messagesContainer) {
            messagesContainer.scrollTop = messagesContainer.scrollHeight;
        }

        // 聚焦到输入框
        var messageInput = document.getElementById('messageInput');
        if (messageInput) {
            messageInput.focus();
        }
    };
    document.addEventListener('DOMContentLoaded', function() {
        const messageInput = document.getElementById('messageInput');
        if (messageInput) {
            messageInput.addEventListener('focus', () => {
                messageInput.style.borderColor = '#4a6ee0';
            });
            messageInput.addEventListener('blur', () => {
                messageInput.style.borderColor = '#ddd';
            });
        }
    });

</script>
</body>
</html>