package Models;
import java.sql.Timestamp;

public class Like {
    private int id;
    private int userId;
    private int postId;
    private Timestamp createdAt;

    public Like(int id, int userId, int postId, Timestamp createdAt) {
        this.id = id;
        this.userId = userId;
        this.postId = postId;
        this.createdAt = createdAt;
    }

    public Like() {}

    public int getId() { return id; }
    public int getUserId() { return userId; }
    public int getPostId() { return postId; }
    public Timestamp getCreatedAt() { return createdAt; }

    public void setId(int id) { this.id = id; }
    public void setUserId(int userId) { this.userId = userId; }
    public void setPostId(int postId) { this.postId = postId; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}