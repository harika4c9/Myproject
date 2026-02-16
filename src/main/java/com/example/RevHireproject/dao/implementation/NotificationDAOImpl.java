package com.example.RevHireproject.dao.implementation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.example.RevHireproject.config.DBConnection;
import com.example.RevHireproject.dao.NotificationDAO;
import com.example.RevHireproject.models.Notification;

public class NotificationDAOImpl implements NotificationDAO {

	    @Override
	    public boolean sendNotification(Notification notification) {
	        String sql = "INSERT INTO notifications (user_id, message) VALUES (?, ?)";
	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setInt(1, notification.getUserId());
	            ps.setString(2, notification.getMessage());
	            return ps.executeUpdate() > 0;
	        } catch (SQLException e) {
	            e.printStackTrace();
	            return false;
	        }
	    }

//	    @Override
//	    public List<Notification> getNotificationsByUserId(int userId) {
//	        List<Notification> list = new ArrayList<>();
//	        String sql = "SELECT notification_id, user_id, message, is_read, created_at " +
//	                 "FROM notifications WHERE user_id = ? ORDER BY created_at DESC";
//	        try (Connection con = DBConnection.getConnection();
//	             PreparedStatement ps = con.prepareStatement(sql)) {
//	            ps.setInt(1, userId);
//	            try(ResultSet rs = ps.executeQuery()){
//	            while (rs.next()) {
//	                Notification n = new Notification();
//	                n.setNotificationId(rs.getInt("notification_id"));
//	                n.setUserId(rs.getInt("user_id"));
//	                n.setMessage(rs.getString("message"));
//	                // Convert 0/1 to boolean
//	                n.setRead(rs.getInt("is_read") == 1);
//	                n.setCreatedAt(rs.getTimestamp("created_at"));
//	                list.add(n);
//	            }
//	            }
//	        } catch (SQLException e) {
//	        	System.err.println("Error fetching notifications: " + e.getMessage());  
//	        }
//	        return list;
//	    }

	    @Override
	    public boolean markAsRead(int notificationId) {
	        String sql = "UPDATE notifications SET is_read = 1 WHERE notification_id = ?";
	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setInt(1, notificationId);
	            return ps.executeUpdate() > 0;
	        } catch (SQLException e) {
	            e.printStackTrace();
	            return false;
	        }
	    }
	    @Override
	    public boolean createNotification(int userId, String message) {

	        String sql = "INSERT INTO notifications (user_id, message) VALUES (?, ?)";

	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {

	            ps.setInt(1, userId);
	            ps.setString(2, message);
	            return ps.executeUpdate() > 0;

	        } catch (Exception e) {
	            e.printStackTrace();
	            return false;
	        }
	    }
	    @Override
	    public List<Notification> getNotificationsByUserId(int userId) {
	        List<Notification> notifications = new ArrayList<>();

	        // 1. Fixed SQL: Added notification_id and is_read to the SELECT list
	        String sql = "SELECT notification_id, message, is_read, created_at " +
	                     "FROM notifications " +
	                     "WHERE user_id = ? " +
	                     "ORDER BY created_at DESC";

	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {

	            ps.setInt(1, userId);
	            try (ResultSet rs = ps.executeQuery()) {
	                while (rs.next()) {
	                    Notification n = new Notification();
	                    
	                    // 2. Use the correct setters defined in your Notification model
	                    n.setNotificationId(rs.getInt("notification_id"));
	                    n.setMessage(rs.getString("message"));
	                    
	                    // Oracle often uses numbers (0/1) or chars (Y/N) for booleans
	                    // If your DB uses 0/1, use: rs.getInt("is_read") == 1
	                    n.setRead(rs.getInt("is_read")==1); 
	                    
	                    n.setCreatedAt(rs.getTimestamp("created_at"));
	                    
	                    notifications.add(n);
	                }
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }

	        return notifications;
	    }
}
	    