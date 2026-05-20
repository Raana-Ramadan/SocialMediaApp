package Models;
import java.util.ArrayList;
import java.util.List;

public class User {

    private int userId;
    private String name;
    private String email;
    private String passwordHash;
    private Profile profile;
    private List<Post> posts;

    public User(int userId, String name, String email, String passwordHash) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.passwordHash = passwordHash;
        this.posts = new ArrayList<>();
    }

    public User(String name, String email, String passwordHash) {
        this(0, name, email, passwordHash);
    }


    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public Profile getProfile() {
        return profile;
    }

    public List<Post> getPosts() {
        return posts;
    }


    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setProfile(Profile profile) {
        this.profile = profile;
    }


    public void addPost(Post post) {
        posts.add(post);
    }

    public void removePost(Post post) {
        posts.remove(post);
    }

    @Override
    public String toString() {
        return name + " (" + email + ")";
    }
}