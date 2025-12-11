// chat.js
document.addEventListener('DOMContentLoaded', function() {
    // 检查登录状态
    checkLoginStatus();

    // 初始化模拟数据（在实际部署中这些数据将由后端生成）
    if (document.getElementById('chatPage').style.display !== 'none') {
        initMockData();
    }
});

/**
 * 检查用户登录状态
 */
function checkLoginStatus() {
    // 在实际应用中，这里应该检查session状态
    // 为演示目的，我们假设用户已登录，显示聊天页面
    // 实际部署时应根据后端返回的内容决定显示哪个页面

    const urlParams = new URLSearchParams(window.location.search);
    const action = urlParams.get('action');

    if (action === 'login' || window.location.pathname.includes('login')) {
        document.getElementById('loginPage').style.display = 'block';
        document.getElementById('chatPage').style.display = 'none';
    } else {
        document.getElementById('loginPage').style.display = 'none';
        document.getElementById('chatPage').style.display = 'flex';

        // 自动滚动到消息底部
        scrollToBottom();
    }
}

/**
 * 初始化模拟数据（仅用于演示）
 */
function initMockData() {
    // 模拟用户列表数据
    const mockUsers = ['张三', '李四', '王五', '赵六', '钱七', '孙八'];
    const userListElement = document.getElementById('userList');
    const userCountElement = document.getElementById('userCount');

    // 渲染用户列表
    mockUsers.forEach(user => {
        const userItem = document.createElement('div');
        userItem.className = 'user-item';

        const avatar = document.createElement('div');
        avatar.className = 'user-avatar';
        avatar.textContent = user.charAt(0);

        const userName = document.createElement('div');
        userName.className = 'user-name';
        userName.textContent = user;

        userItem.appendChild(avatar);
        userItem.appendChild(userName);
        userListElement.appendChild(userItem);
    });

    userCountElement.textContent = mockUsers.length;

    // 模拟消息数据
    const mockMessages = [
        { sender: '系统', content: '欢迎来到公共聊天室！', time: '10:00', type: 'system' },
        { sender: '张三', content: '大家好！', time: '10:01', type: 'other' },
        { sender: '李四', content: '你好！', time: '10:02', type: 'other' },
        { sender: '您', content: '很高兴见到大家！', time: '10:03', type: 'own' },
        { sender: '王五', content: '今天天气不错', time: '10:04', type: 'other' },
        { sender: '系统', content: '赵六加入了聊天室', time: '10:05', type: 'system' }
    ];

    const messagesContainer = document.getElementById('messagesContainer');

    // 渲染消息
    mockMessages.forEach(msg => {
        renderMessage(msg, messagesContainer);
    });

    // 自动滚动到最新消息
    scrollToBottom();
}

/**
 * 渲染单条消息
 */
function renderMessage(msg, container) {
    const messageElement = document.createElement('div');

    if (msg.type === 'system') {
        messageElement.className = 'message system-message';
        messageElement.innerHTML = `
            <div class="message-content">${msg.content}</div>
        `;
    } else {
        messageElement.className = `message ${msg.type}`;
        messageElement.innerHTML = `
            <div class="message-header">
                <span class="message-sender">${msg.sender}</span>
                <span class="message-time">${msg.time}</span>
            </div>
            <div class="message-content">${msg.content}</div>
        `;
    }

    container.appendChild(messageElement);
}

/**
 * 滚动到消息底部
 */
function scrollToBottom() {
    const messagesContainer = document.getElementById('messagesContainer');
    if (messagesContainer) {
        messagesContainer.scrollTop = messagesContainer.scrollHeight;
    }
}

/**
 * 处理消息发送（如果需要前端验证可以在这里添加）
 */
function handleMessageSend(event) {
    const messageInput = event.target.querySelector('input[name="message"]');
    if (messageInput && messageInput.value.trim() === '') {
        event.preventDefault();
        return false;
    }
    return true;
}

/**
 * 处理登录表单提交
 */
function handleLogin(event) {
    const usernameInput = event.target.querySelector('input[name="username"]');
    if (usernameInput && usernameInput.value.trim() === '') {
        event.preventDefault();
        alert('请输入用户名');
        return false;
    }
    return true;
}

// 为表单添加事件监听器
document.addEventListener('DOMContentLoaded', function() {
    const messageForm = document.querySelector('.message-form');
    const loginForm = document.querySelector('.login-form');

    if (messageForm) {
        messageForm.addEventListener('submit', handleMessageSend);
    }

    if (loginForm) {
        loginForm.addEventListener('submit', handleLogin);
    }
});