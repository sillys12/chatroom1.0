package org.example.chatroom;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class ChatRoomManager {
    private static ChatRoomManager instance;

    // 线程安全的存储结构
    private List<ChatMessage> chatMessages;
    private Map<String, OnlineUser> onlineUsers;
    private Set<String> activeUsernames;

    private ChatRoomManager() {
        chatMessages = new CopyOnWriteArrayList<>();
        onlineUsers = new ConcurrentHashMap<>();
        activeUsernames = ConcurrentHashMap.newKeySet();
    }

    public static synchronized ChatRoomManager getInstance() {
        if (instance == null) {
            instance = new ChatRoomManager();
        }
        return instance;
    }

    // 用户管理方法
    public boolean addUser(String username, String sessionId) {
        if (activeUsernames.contains(username)) {
            return false; // 用户名已存在
        }

        OnlineUser user = new OnlineUser(username, sessionId);
        onlineUsers.put(sessionId, user);
        activeUsernames.add(username);

        // 添加系统消息
        addSystemMessage(username + " 加入了聊天室");
        return true;
    }

    public void removeUser(String sessionId) {
        OnlineUser user = onlineUsers.remove(sessionId);
        if (user != null) {
            activeUsernames.remove(user.getUsername());
            addSystemMessage(user.getUsername() + " 离开了聊天室");
        }
    }

    public OnlineUser getUser(String sessionId) {
        return onlineUsers.get(sessionId);
    }

    public Collection<OnlineUser> getOnlineUsers() {
        return onlineUsers.values();
    }

    public int getOnlineUserCount() {
        return onlineUsers.size();
    }

    // 消息管理方法
    public void addUserMessage(String username, String message) {
        ChatMessage chatMessage = new ChatMessage(username, message, ChatMessage.MessageType.USER);
        chatMessages.add(chatMessage);
    }

    public void addSystemMessage(String message) {
        ChatMessage chatMessage = new ChatMessage("系统", message, ChatMessage.MessageType.SYSTEM);
        chatMessages.add(chatMessage);
    }

    public List<ChatMessage> getChatMessages() {
        return new ArrayList<>(chatMessages);
    }

    public List<ChatMessage> getRecentMessages(int count) {
        int total = chatMessages.size();
        if (total <= count) {
            return new ArrayList<>(chatMessages);
        }
        return new ArrayList<>(chatMessages.subList(total - count, total));
    }

    // 清理不活跃用户
    public void cleanupInactiveUsers(long timeout) {
        long currentTime = System.currentTimeMillis();
        Iterator<Map.Entry<String, OnlineUser>> iterator = onlineUsers.entrySet().iterator();

        while (iterator.hasNext()) {
            Map.Entry<String, OnlineUser> entry = iterator.next();
            OnlineUser user = entry.getValue();

            if (currentTime - user.getLastActivity() > timeout) {
                iterator.remove();
                activeUsernames.remove(user.getUsername());
                addSystemMessage(user.getUsername() + " 因超时被自动踢出");
            }
        }
    }
}