package com.example.RevHireproject.dao.implementation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.example.RevHireproject.config.DBConnection;
import com.example.RevHireproject.dao.PostJobDAO;
import com.example.RevHireproject.models.Job;

public class PostJobDAOImpl implements PostJobDAO {
    @Override
    public int saveJobAndReturnId(Job job) {
        String sql = "INSERT INTO jobs (employer_id, title, description, experience_required, " +
                     "education_required, location, salary_min, salary_max, job_type, deadline) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        // Use Statement.RETURN_GENERATED_KEYS to get the new Job ID
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, new String[]{"JOB_ID"})) {
            
            pstmt.setInt(1, job.getEmployerId());
            pstmt.setString(2, job.getTitle());
            pstmt.setString(3, job.getDescription());
            pstmt.setInt(4, job.getExperienceRequired());
            pstmt.setString(5, job.getEducationRequired());
            pstmt.setString(6, job.getLocation());
            pstmt.setDouble(7, job.getSalaryMin());
            pstmt.setDouble(8, job.getSalaryMax());
            pstmt.setString(9, job.getJobType());
            pstmt.setDate(10, job.getDeadline());

            int affectedRows = pstmt.executeUpdate();
            if (affectedRows > 0) {
                try (var rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) return rs.getInt(1);
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return -1;
    }

    @Override
    public int getOrCreateSkill(String skillName) {
        // 1. Check if skill exists (Skill Master check)
        String selectSql = "SELECT skill_id FROM skills WHERE UPPER(skill_name) = UPPER(?)";
        String insertSql = "INSERT INTO skills (skill_name) VALUES (?)";

        try (Connection conn = DBConnection.getConnection()) {
            // Try select
            try (PreparedStatement pstmt = conn.prepareStatement(selectSql)) {
                pstmt.setString(1, skillName);
                var rs = pstmt.executeQuery();
                if (rs.next()) return rs.getInt("skill_id");
            }
            // If not found, insert (Custom Skill handling)
            try (PreparedStatement pstmt = conn.prepareStatement(insertSql, new String[]{"SKILL_ID"})) {
                pstmt.setString(1, skillName);
                pstmt.executeUpdate();
                var rs = pstmt.getGeneratedKeys();
                if (rs.next()) return rs.getInt(1);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return -1;
    }

    @Override
    public boolean linkSkillToJob(int jobId, int skillId) {
        String sql = "INSERT INTO job_skills (job_id, skill_id) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, jobId);
            pstmt.setInt(2, skillId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            return false; // Likely already linked
        }
    }

}
