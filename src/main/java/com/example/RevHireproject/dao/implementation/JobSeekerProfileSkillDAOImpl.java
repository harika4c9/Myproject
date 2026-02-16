package com.example.RevHireproject.dao.implementation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.example.RevHireproject.config.DBConnection;
import com.example.RevHireproject.dao.JobSeekerProfileSkillDAO;
import com.example.RevHireproject.models.JobSeekerProfileSkill;

public class JobSeekerProfileSkillDAOImpl implements JobSeekerProfileSkillDAO {

    @Override
    public boolean saveOrUpdateProfile(JobSeekerProfileSkill profile) {
        String sql = "MERGE INTO job_seeker_profile target " +
                     "USING (SELECT ? as user_id FROM dual) source " +
                     "ON (target.user_id = source.user_id) " +
                     "WHEN MATCHED THEN " +
                     "  UPDATE SET full_name = ?, phone = ?, location = ?, total_experience = ? " +
                     "WHEN NOT MATCHED THEN " +
                     "  INSERT (user_id, full_name, phone, location, total_experience) " +
                     "  VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, profile.getUserId());
            ps.setString(2, profile.getFullName());
            ps.setString(3, profile.getPhone());
            ps.setString(4, profile.getLocation());
            ps.setInt(5, profile.getTotalExperience());
            
            ps.setInt(6, profile.getUserId());
            ps.setString(7, profile.getFullName());
            ps.setString(8, profile.getPhone());
            ps.setString(9, profile.getLocation());
            ps.setInt(10, profile.getTotalExperience());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
        	System.err.println("Error saving skill profile: " + e.getMessage());
            return false;
        }
    }

    @Override
    public JobSeekerProfileSkill getProfileByUserId(int userId) {
        String sql = "SELECT * FROM job_seeker_profile WHERE user_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    JobSeekerProfileSkill profile = new JobSeekerProfileSkill();
                    profile.setUserId(rs.getInt("user_id"));
                    profile.setFullName(rs.getString("full_name"));
                    profile.setPhone(rs.getString("phone"));
                    profile.setLocation(rs.getString("location"));
                    profile.setTotalExperience(rs.getInt("total_experience"));
                    return profile;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}