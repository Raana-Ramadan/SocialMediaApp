package Models;

import java.time.LocalDateTime;

public class Notification {

    private int id;
    private int senderId;
    private int receiverId;
    private String type;          
    private Integer postId;       
    private String message;
    private boolean isRead;
    private LocalDateTime createdAt;

    public Notification(int id, int senderId, int receiverId, String type,
                        Integer postId, String message, boolean isRead, LocalDateTime createdAt) {
        this.id = id;
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.type = type;
        this.postId = postId;
        this.message = message;
        this.isRead = isRead;
        this.createdAt = createdAt;
    }

    public Notification(int senderId, int receiverId, String type, Integer postId, String message) {
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.type = type;
        this.postId = postId;          
        this.message = message;
        this.isRead = false;           
        this.createdAt = LocalDateTime.now();
    }

    public int getId() { return id; }
    public int getSenderId() { return senderId; }
    public int getReceiverId() { return receiverId; }
    public String getType() { return type; }
    public Integer getPostId() { return postId; }
    public String getMessage() { return message; }
    public boolean isRead() { return isRead; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setId(int id) { this.id = id; }
    public void setRead(boolean read) { this.isRead = read; }
    public void setSenderId(int senderId) { this.senderId = senderId; }
    public void setReceiverId(int receiverId) { this.receiverId = receiverId; }
    public void setType(String type) { this.type = type; }
    public void setPostId(Integer postId) { this.postId = postId; }
    public void setMessage(String message) { this.message = message; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public boolean isRelatedToPost() {
        return postId != null;
    }
}