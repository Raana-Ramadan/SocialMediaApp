package DAO;

import DB.DBConnection;
import Models.Profile;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProfileDAO {

    public void createProfile(Profile profile) {
        String query = "INSERT INTO profiles (user_id, bio, profile_picture) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, profile.getUserId());
            stmt.setString(2, profile.getBio());
            stmt.setString(3, profile.getProfilePicturePath());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateProfile(Profile profile) {
        String query = "UPDATE profiles SET bio=?, profile_picture=? WHERE user_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, profile.getBio());
            stmt.setString(2, profile.getProfilePicturePath());
            stmt.setInt(3, profile.getUserId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Profile getProfileByUserId(int userId) {
        String query = "SELECT * FROM profiles WHERE user_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                int profileId = rs.getInt("id");
                String bio = rs.getString("bio");
                String picture = rs.getString("profile_picture");

                return new Profile(profileId, userId, bio, picture);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; 
    }
}