package Models;

import java.sql.Timestamp;

public class Comment {
    private int id;
    private int userId;
    private int postId;
    private String comment;
    private Timestamp createdAt;

   
    public Comment(int id, int userId, int postId, String comment, Timestamp createdAt) {
        this.id = id;
        this.userId = userId;
        this.postId = postId;
        this.comment = comment;
        this.createdAt = createdAt;
    }

   
    public Comment() {}

   
    public int getId() { return id; }
    public int getUserId() { return userId; }
    public int getPostId() { return postId; }
    public String getContent() { return comment; }
    public Timestamp getCreatedAt() { return createdAt; }

   
    public void setId(int id) { this.id = id; }
    public void setUserId(int userId) { this.userId = userId; }
    public void setPostId(int postId) { this.postId = postId; }
    public void setContent(String content) { this.comment = content; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}