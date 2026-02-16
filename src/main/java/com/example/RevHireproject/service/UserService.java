package com.example.RevHireproject.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.example.RevHireproject.config.DBConnection;
import com.example.RevHireproject.dao.UserDAO;
import com.example.RevHireproject.dao.implementation.UserDAOimpl;
import com.example.RevHireproject.models.JobSeekerProfile;
import com.example.RevHireproject.models.User;

public class UserService {

    private UserDAO userDAO = new UserDAOimpl();

    // ===== REGISTER =====
    public String registerUser(User user) {
        // 1. Check if email is already in the database
        if (userDAO.emailExists(user.getEmail())) {
            return "FAILURE: The email '" + user.getEmail() + "' is already registered. Please login or use a different email.";
        }

        // 2. Only if email is unique, proceed to register
        boolean success = userDAO.registerUser(user);
        if (success) {
            return "SUCCESS: User registered successfully.";
        }
        return "FAILURE: Registration failed due to a system error.";
    }
    // ===== LOGIN =====
    public User loginUser(String email, String password) {

        User user = null;

        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM users WHERE email = ? AND password = ?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                user = new User();
                user.setUserId(rs.getInt("user_id"));   // 🚨 REQUIRED
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                user.setRole(rs.getString("role"));
            }

        } catch (Exception e) {
            e.printStackTrace(); // DO NOT REMOVE
        }

        return user;
    }
    public boolean createProfile(JobSeekerProfile profile) {

        boolean status = false;

        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO job_seeker_profiles " +
                         "(user_id, full_name, phone, location, total_experience) " +
                         "VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, profile.getUserId());
            ps.setString(2, profile.getFullName());
            ps.setString(3, profile.getPhone());
            ps.setString(4, profile.getLocation());
            ps.setInt(5, profile.getTotalExperience());

            int rows = ps.executeUpdate();
            status = (rows) > 0;;

        } catch (Exception e) {
            e.printStackTrace(); // 🔥 MUST BE HERE
        }

        return status;
    }


    // ===== FORGOT PASSWORD =====
    public String getSecurityQuestion(String email) {
        return userDAO.getSecurityQuestion(email);
    }

    public boolean validateSecurityAnswer(String email, String answer) {
        return userDAO.validateSecurityAnswer(email, answer);
    }

    public boolean updatePassword(String email, String newPassword) {
        return userDAO.updatePassword(email, newPassword);
    }

    public String resetPassword(String email, String newPass) {
        if(userDAO.updatePassword(email, newPass)) {
            return "SUCCESS: Password Reset.";
        }
        return "FAILURE: Could not reset password.";
    }

    public boolean verifySecurityAnswer(String email, String answer) {
        return userDAO.validateSecurityAnswer(email, answer);
    }
}
