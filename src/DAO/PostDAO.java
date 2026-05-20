package DAO;

import DB.DBConnection;
import Models.Post;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PostDAO {

    public List<Post> getNewsFeed(int userId) {

        List<Post> feed = new ArrayList<>();

        String sql =
                "SELECT p.id, p.user_id, p.content, p.privacy, p.created_at, u.name AS username " +
                "FROM posts p " +
                "LEFT JOIN friends f ON ( " +
                "   (f.user_id=? AND f.friend_id=p.user_id AND f.status='ACCEPTED') " +
                "   OR " +
                "   (f.friend_id=? AND f.user_id=p.user_id AND f.status='ACCEPTED') " +
                ") " +
                "JOIN users u ON u.id = p.user_id " +
                "WHERE " +
                "   p.user_id=? " +                        
                "   OR p.privacy='PUBLIC' " +               
                "   OR (p.privacy='FRIENDS' AND f.id IS NOT NULL) " + 
                "ORDER BY p.created_at DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, userId);
            ps.setInt(3, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Post post = new Post(
                        rs.getInt("id"),
                        rs.getInt("user_id"),
                        rs.getString("content"),
                        null, 
                        rs.getTimestamp("created_at")
                );

                post.setUserName(rs.getString("username"));
                post.setPrivacy(rs.getString("privacy"));

                feed.add(post);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return feed;
    }
    

    public boolean addPost(Post post) {

        String sql = "INSERT INTO posts (user_id, content, privacy) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, post.getUserId());
            ps.setString(2, post.getContent());
            ps.setString(3, post.getPrivacy());   
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public void createPost(Post post) {
        String query = "INSERT INTO posts (user_id, content, privacy) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, post.getUserId());
            stmt.setString(2, post.getContent());
            stmt.setString(3, post.getPrivacy() != null ? post.getPrivacy() : "PUBLIC"); 

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public List<Post> getPostsByUser(int userId) {
    	List<Post> posts = new ArrayList<>();
        String sql = "SELECT p.*, u.name AS username FROM posts p JOIN users u ON u.id = p.user_id WHERE p.user_id=? ORDER BY created_at DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Post post = new Post(
                    rs.getInt("id"),
                    rs.getInt("user_id"),
                    rs.getString("content"),
                    rs.getString("image_path"),
                    rs.getTimestamp("created_at")
                );
                post.setUserName(rs.getString("username"));
                posts.add(post);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return posts;
    }
    public List<Post> searchPosts(String queryText) {
        List<Post> posts = new ArrayList<>();
        String sql = "SELECT p.*, u.name AS username FROM posts p " +
                     "JOIN users u ON u.id = p.user_id " +
                     "WHERE p.content LIKE ? " +
                     "ORDER BY p.created_at DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + queryText + "%"); 
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Post post = new Post(
                    rs.getInt("id"),
                    rs.getInt("user_id"),
                    rs.getString("content"),
                    rs.getString("image_path"),
                    rs.getTimestamp("created_at")
                );
                post.setUserName(rs.getString("username"));
                posts.add(post);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return posts;
    }
}