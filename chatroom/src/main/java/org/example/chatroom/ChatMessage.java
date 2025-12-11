package org.example.chatroom;

import java.io.Serializable;
import java.util.Date;

public class ChatMessage implements Serializable {
    private String username;
    private String message;
    private long timestamp;
    private MessageType type;

    public enum MessageType {
        USER, SYSTEM
    }

    public ChatMessage(String username, String message, MessageType type) {
        this.username = username;
        this.message = message;
        this.timestamp = System.currentTimeMillis();
        this.type = type;
    }

    // Getter和Setter方法
    public String getUsername() { return username; }
    public String getMessage() { return message; }
    public long getTimestamp() { return timestamp; }
    public MessageType getType() { return type; }

    public String getFormattedTime() {
        return new Date(timestamp).toString();
    }

    public boolean isSystemMessage() {
        return type == MessageType.SYSTEM;
    }
}