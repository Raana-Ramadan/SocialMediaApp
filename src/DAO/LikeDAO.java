package DAO;

import java.sql.*;
import DB.DBConnection;
import Models.Notification;
import Models.User;

public class LikeDAO {

    public boolean addLike(int userId, int postId) {
        String sql = "INSERT INTO likes (user_id, post_id) VALUES (?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, postId);
            int result = ps.executeUpdate();

            if (result > 0) {

              
                String getOwner = "SELECT user_id FROM posts WHERE id = ?";
                try (PreparedStatement ownerPs = conn.prepareStatement(getOwner)) {
                    ownerPs.setInt(1, postId);
                    ResultSet rs = ownerPs.executeQuery();

                    if (rs.next()) {
                        int postOwnerId = rs.getInt("user_id");

                        if (postOwnerId != userId) {
                            
                            User liker = new UserDAO().getUserById(userId);

                            Notification notification = new Notification(
                                    userId,
                                    postOwnerId,
                                    "LIKE",
                                    postId,
                                    liker.getName() + " liked your post"
                            );

                            NotificationDAO.addNotification(notification);
                        }
                    }
                }

                return true;
            }

            return false;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public int countLikes(int postId) {
        String sql = "SELECT COUNT(*) FROM likes WHERE post_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, postId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public boolean isLiked(int userId, int postId) {
        String sql = "SELECT * FROM likes WHERE user_id=? AND post_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, postId);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}