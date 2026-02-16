package com.example.RevHireproject.dao.implementation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.example.RevHireproject.config.DBConnection;
import com.example.RevHireproject.dao.JobSeekerProfileDAO;
// import com.example.RevHireproject.models.JobSeekerProfile;
import com.example.RevHireproject.models.JobSeekerProfile;

public class JobSeekerProfileDAOImpl implements JobSeekerProfileDAO {

    @Override
    public boolean save(JobSeekerProfile profile) {
        String query = "INSERT INTO job_seeker_profile (user_id, full_name, phone, location, total_experience) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, profile.getUserId());
            pstmt.setString(2, profile.getFullName());
            pstmt.setString(3, profile.getPhone());
            pstmt.setString(4, profile.getLocation());
            pstmt.setInt(5, profile.getTotalExperience());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public JobSeekerProfile findByUserId(int userId) {
        String query = "SELECT * FROM job_seeker_profile WHERE user_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                JobSeekerProfile profile = new JobSeekerProfile();
                profile.setUserId(rs.getInt("user_id"));
                profile.setFullName(rs.getString("full_name"));
                profile.setPhone(rs.getString("phone"));
                profile.setLocation(rs.getString("location"));
                profile.setTotalExperience(rs.getInt("total_experience"));
                return profile;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean update(JobSeekerProfile profile) {
        String query = "UPDATE job_seeker_profile SET full_name=?, phone=?, location=?, total_experience=? WHERE user_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, profile.getFullName());
            pstmt.setString(2, profile.getPhone());
            pstmt.setString(3, profile.getLocation());
            pstmt.setInt(4, profile.getTotalExperience());
            pstmt.setInt(5, profile.getUserId());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
