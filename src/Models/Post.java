package Models;

import java.sql.Timestamp;

public class Post {
    private int id;
    private int userId;
    private String content;
    private String imagePath;
    private Timestamp createdAt;
    
    private String userName; 

    public Post(int id, int userId, String content, String imagePath, Timestamp createdAt) {
        this.id = id;
        this.userId = userId;
        this.content = content;
        this.imagePath = imagePath;
        this.createdAt = createdAt;
    }

    public Post() {}
    public Post(int userId, String content, String imagePath) {
        this.userId = userId;
        this.content = content;
        this.imagePath = imagePath;
    }

    public int getId() { return id; }
    public int getUserId() { return userId; }
    public String getContent() { return content; }
    public String getImagePath() { return imagePath; }
    public Timestamp getCreatedAt() { return createdAt; }
    public String getUserName() { return userName; }

    public void setId(int id) { this.id = id; }
    public void setUserId(int userId) { this.userId = userId; }
    public void setContent(String content) { this.content = content; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
    public void setUserName(String userName) { this.userName = userName; }

private String privacy;

public String getPrivacy() {
    return privacy;
}

public void setPrivacy(String privacy) {
    this.privacy = privacy;
}}