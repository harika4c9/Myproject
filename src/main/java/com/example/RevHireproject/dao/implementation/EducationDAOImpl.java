package com.example.RevHireproject.dao.implementation;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.example.RevHireproject.config.DBConnection;
import com.example.RevHireproject.dao.EducationDAO;
import com.example.RevHireproject.models.Education;

public  class EducationDAOImpl implements EducationDAO {

	    @Override
	    public boolean updateEducation(Education edu) {
	        String sql = "UPDATE education SET degree = ?, institution = ?, start_year = ?, end_year = ? WHERE education_id = ?";
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {
	            ps.setString(1, edu.getDegree());
	            ps.setString(2, edu.getInstitution());
	            ps.setInt(3, edu.getStartYear());
	            ps.setInt(4, edu.getEndYear());
	            ps.setInt(5, edu.getEducationId());
	            return ps.executeUpdate() > 0;
	        } catch (SQLException e) {
	            e.printStackTrace();
	            return false;
	        }
	    }

	    @Override
	    public boolean deleteEducation(int educationId) {
	        String sql = "DELETE FROM education WHERE education_id = ?";
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {
	            ps.setInt(1, educationId);
	            return ps.executeUpdate() > 0;
	        } catch (SQLException e) {
	            e.printStackTrace();
	            return false;
	        }
	    }

	    @Override
	public boolean addEducation(Education edu) {
	    // We use a subquery to find the resume_id in ONE step. 
	    // This replaces the two separate queries you had.
	    String sql = "INSERT INTO education (resume_id, degree, institution, start_year, end_year) " +
	                 "VALUES ((SELECT resume_id FROM resume WHERE user_id = ?), ?, ?, ?, ?)";
	
	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {
	        
	        ps.setInt(1, edu.getUserId());
	        ps.setString(2, edu.getDegree());
	        ps.setString(3, edu.getInstitution());
	        ps.setInt(4, edu.getStartYear());
	        ps.setInt(5, edu.getEndYear());
	
	        return ps.executeUpdate() > 0;
	    } catch (SQLException e) {
	        System.err.println("Error adding education: " + e.getMessage());
	        return false;
	    }
	}
	    @Override
	    public List<Education> getEducationByUserId(int userId) {
	        List<Education> list = new ArrayList<>();
	        // JOIN is necessary because education table links to resume, not directly to users
	        String sql = "SELECT e.* FROM education e JOIN resume r ON e.resume_id = r.resume_id WHERE r.user_id = ?";
	        
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {
	            ps.setInt(1, userId);
	            ResultSet rs = ps.executeQuery();
	            while (rs.next()) {
	                Education edu = new Education();
	                edu.setEducationId(rs.getInt("education_id")); // CRITICAL for Edit/Delete
	                edu.setResumeId(rs.getInt("resume_id"));
	                edu.setDegree(rs.getString("degree"));
	                edu.setInstitution(rs.getString("institution"));
	                edu.setStartYear(rs.getInt("start_year"));
	                edu.setEndYear(rs.getInt("end_year"));
	                list.add(edu);
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return list;
	    }
}