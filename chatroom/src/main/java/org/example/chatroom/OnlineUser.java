package org.example.chatroom;

import java.io.Serializable;

public class OnlineUser implements Serializable {
    private String username;
    private String sessionId;
    private long loginTime;
    private long lastActivity;

    public OnlineUser(String username, String sessionId) {
        this.username = username;
        this.sessionId = sessionId;
        this.loginTime = System.currentTimeMillis();
        this.lastActivity = System.currentTimeMillis();
    }

    // Getter和Setter方法
    public String getUsername() { return username; }
    public String getSessionId() { return sessionId; }
    public long getLoginTime() { return loginTime; }
    public long getLastActivity() { return lastActivity; }

    public void updateActivity() {
        this.lastActivity = System.currentTimeMillis();
    }

    public long getInactiveDuration() {
        return System.currentTimeMillis() - lastActivity;
    }
}
