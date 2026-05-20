package DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import DB.DBConnection;
import Models.Notification;
import Models.User;

public class FriendDAO {

	public boolean sendRequest(int userId, int friendId) {
	    String sql = "INSERT INTO friends (user_id, friend_id, status) VALUES (?, ?, 'PENDING')";

	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setInt(1, userId);
	        ps.setInt(2, friendId);

	        int result = ps.executeUpdate();

	        if (result > 0 && userId != friendId) {
	            User sender = new UserDAO().getUserById(userId);

	            Notification notification = new Notification(
	                    userId,
	                    friendId,
	                    "FRIEND_REQUEST",
	                    null,
	                    sender.getName() + " sent you a friend request"
	            );

	            NotificationDAO.addNotification(notification);
	            return true;
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return false;
	}

	public boolean acceptRequest(int userId, int friendId) {
	    String sql = "UPDATE friends SET status='ACCEPTED' WHERE user_id=? AND friend_id=?";

	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setInt(1, friendId); 
	        ps.setInt(2, userId);   

	        int updated = ps.executeUpdate();
	        if (updated > 0) {
	            User accepter = new UserDAO().getUserById(userId);

	            Notification notification = new Notification(
	                    userId,
	                    friendId,
	                    "FRIEND_ACCEPTED",
	                    null,
	                    accepter.getName() + " accepted your friend request"
	            );

	            NotificationDAO.addNotification(notification);
	            return true;
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return false;
	}
    
    public List<Integer> getFriends(int userId) {

        List<Integer> friends = new ArrayList<>();

        String sql =
                "SELECT friend_id FROM friends WHERE user_id=? AND status='ACCEPTED' " +
                "UNION " +
                "SELECT user_id FROM friends WHERE friend_id=? AND status='ACCEPTED'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, userId);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                friends.add(rs.getInt(1));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return friends;
    }

    
    public List<Integer> getPendingRequests(int userId) {

        List<Integer> requests = new ArrayList<>();

        String sql = "SELECT user_id FROM friends WHERE friend_id=? AND status='PENDING'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                requests.add(rs.getInt("user_id"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return requests;
    }
}