package DAO;

import DB.DBConnection;
import Models.Notification;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NotificationDAO {

    public List<Notification> getNotificationsForUser(int userId){
        List<Notification> list = new ArrayList<>();
        String sql = "SELECT * FROM notifications WHERE receiver_id=? ORDER BY created_at DESC";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
            	Integer postId = rs.getObject("post_id") != null ? rs.getInt("post_id") : null;

            	Notification n = new Notification(
            	    rs.getInt("id"),
            	    rs.getInt("sender_id"),
            	    rs.getInt("receiver_id"),
            	    rs.getString("type"),
            	    postId,
            	    rs.getString("message"),
            	    rs.getBoolean("is_read"),
            	    rs.getTimestamp("created_at").toLocalDateTime()
            	);
                list.add(n);
            }
        } catch(Exception e){
            e.printStackTrace();
        }
        return list;
    }

    public void markAsRead(int notificationId){
        String sql = "UPDATE notifications SET is_read=TRUE WHERE id=?";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, notificationId);
            ps.executeUpdate();
        } catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void addNotification(Notification n){
        String sql = "INSERT INTO notifications (sender_id, receiver_id, type, post_id, message, is_read) VALUES (?,?,?,?,?,?)";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, n.getSenderId());
            ps.setInt(2, n.getReceiverId());
            ps.setString(3, n.getType());
            if(n.getPostId() != null)
                ps.setInt(4, n.getPostId());
            else
                ps.setNull(4, Types.INTEGER);
            ps.setString(5, n.getMessage());
            ps.setBoolean(6, n.isRead());
            ps.executeUpdate();
        } catch(Exception e){
            e.printStackTrace();
        }
    }
}