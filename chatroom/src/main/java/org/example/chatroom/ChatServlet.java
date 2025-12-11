package org.example.chatroom;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/chat")
public class ChatServlet extends HttpServlet {
    private ChatRoomManager chatRoomManager;

    @Override
    public void init() throws ServletException {
        chatRoomManager = ChatRoomManager.getInstance();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);

        // 检查用户是否登录
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("login");
            return;
        }

        String action = request.getParameter("action");
        if ("logout".equals(action)) {
            // 用户退出
            if (session != null) {
                chatRoomManager.removeUser(session.getId());
                session.invalidate();
            }
            response.sendRedirect("login");
            return;
        }

        // 更新用户活动时间
        String sessionId = session.getId();
        OnlineUser user = chatRoomManager.getUser(sessionId);
        if (user != null) {
            user.updateActivity();
        }

        // 清理不活跃用户（30分钟超时）
        chatRoomManager.cleanupInactiveUsers(30 * 60 * 1000);

        // 设置聊天室数据
        request.setAttribute("chatMessages", chatRoomManager.getChatMessages());
        request.setAttribute("onlineUsers", chatRoomManager.getOnlineUsers());
        request.setAttribute("onlineUserCount", chatRoomManager.getOnlineUserCount());

        request.getRequestDispatcher("/chat.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("login");
            return;
        }

        String action = request.getParameter("action");
        if ("send".equals(action)) {
            String message = request.getParameter("message");
            String username = (String) session.getAttribute("username");

            if (message != null && !message.trim().isEmpty()) {
                chatRoomManager.addUserMessage(username, message.trim());
            }
        }

        response.sendRedirect("chat");
    }
}