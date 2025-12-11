package org.example.chatroom;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private ChatRoomManager chatRoomManager;

    @Override
    public void init() throws ServletException {
        chatRoomManager = ChatRoomManager.getInstance();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 显示登录页面
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");

        if (username == null || username.trim().isEmpty()) {
            request.setAttribute("error", "用户名不能为空");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }

        username = username.trim();
        HttpSession session = request.getSession();

        // 尝试添加用户
        if (chatRoomManager.addUser(username, session.getId())) {
            session.setAttribute("username", username);
            response.sendRedirect("chat");
        } else {
            request.setAttribute("error", "用户名已存在，请选择其他用户名");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }
}
