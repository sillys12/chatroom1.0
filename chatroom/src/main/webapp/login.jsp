<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>聊天室登录</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="login-body">
<div class="login-container">
    <div class="login-card">
        <h1>欢迎来到公共聊天室</h1>
        <p>与在线用户实时交流</p>

        <c:if test="${not empty error}">
            <div class="error-message">${error}</div>
        </c:if>

        <form action="login" method="post" class="login-form">
            <input type="text" name="username" placeholder="请输入用户名" required autofocus>
            <button type="submit">进入聊天室</button>
        </form>
    </div>
</div>
</body>
</html>
