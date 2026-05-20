package Models;

public class Friend {
    private int id;
    private int userId;
    private int friendId;
    private String status; 

    public Friend(int id, int userId, int friendId, String status) {
        this.id = id;
        this.userId = userId;
        this.friendId = friendId;
        this.status = status;
    }

    public Friend() {}

    public int getId() { return id; }
    public int getUserId() { return userId; }
    public int getFriendId() { return friendId; }
    public String getStatus() { return status; }

    public void setId(int id) { this.id = id; }
    public void setUserId(int userId) { this.userId = userId; }
    public void setFriendId(int friendId) { this.friendId = friendId; }
    public void setStatus(String status) { this.status = status; }
}