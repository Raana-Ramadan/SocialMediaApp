package DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import DB.DBConnection;
import Models.Comment;
import Models.Notification;
import Models.User;

public class CommentDAO {

    private UserDAO userDAO = new UserDAO();

    public boolean addComment(int userId, int postId, String content) {
        String sql = "INSERT INTO comments (user_id, post_id, comment) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, postId);
            ps.setString(3, content);

            int result = ps.executeUpdate();

            if (result > 0) {
                String getOwner = "SELECT user_id FROM posts WHERE id = ?";
                try (PreparedStatement ownerPs = conn.prepareStatement(getOwner)) {
                    ownerPs.setInt(1, postId);
                    ResultSet rs = ownerPs.executeQuery();

                    if (rs.next()) {
                        int postOwnerId = rs.getInt("user_id");

                        if (postOwnerId != userId) {
                            User commenter = userDAO.getUserById(userId);

                            Notification notification = new Notification(
                                    userId,
                                    postOwnerId,
                                    "COMMENT",
                                    postId,
                                    commenter.getName() + " commented on your post"
                            );

                            NotificationDAO.addNotification(notification);
                        }
                    }
                }
                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public List<Comment> getCommentsByPost(int postId) {
        List<Comment> comments = new ArrayList<>();
        String sql = "SELECT * FROM comments WHERE post_id=? ORDER BY created_at ASC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, postId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Comment comment = new Comment(
                        rs.getInt("id"),
                        rs.getInt("user_id"),
                        rs.getInt("post_id"),
                        rs.getString("comment"),
                        rs.getTimestamp("created_at")
                );
                comments.add(comment);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return comments;
    }
}