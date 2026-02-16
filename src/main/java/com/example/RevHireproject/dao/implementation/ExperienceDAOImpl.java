package com.example.RevHireproject.dao.implementation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.example.RevHireproject.config.DBConnection;
import com.example.RevHireproject.dao.ExperienceDAO;
import com.example.RevHireproject.models.Experience;

public class ExperienceDAOImpl implements ExperienceDAO{
	
	@Override
    public List<Experience> getExperienceByResumeId(int resumeId) {
        List<Experience> list = new ArrayList<>();
        String sql = "SELECT * FROM experience WHERE resume_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, resumeId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Experience exp = new Experience();
                    exp.setExperienceId(rs.getInt("experience_id"));
                    exp.setResumeId(rs.getInt("resume_id"));
                    exp.setCompany(rs.getString("company"));
                    exp.setJobRole(rs.getString("job_role"));
                    exp.setStartDate(rs.getDate("start_date"));
                    exp.setEndDate(rs.getDate("end_date"));
                    exp.setDescription(rs.getString("description"));
                    list.add(exp);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean addExperience(Experience exp) {
        String sql = "INSERT INTO experience (resume_id, company, job_role, start_date, end_date, description) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, exp.getResumeId());
            ps.setString(2, exp.getCompany());
            ps.setString(3, exp.getJobRole());
            ps.setDate(4, exp.getStartDate());
            ps.setDate(5, exp.getEndDate());
            ps.setString(6, exp.getDescription());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean updateExperience(Experience exp) {
        String sql = "UPDATE experience SET company = ?, job_role = ?, description = ? WHERE experience_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, exp.getCompany());
            ps.setString(2, exp.getJobRole());
            ps.setString(3, exp.getDescription());
            ps.setInt(4, exp.getExperienceId());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteExperience(int experienceId) {
        String sql = "DELETE FROM experience WHERE experience_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, experienceId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    
}