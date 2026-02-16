package com.example.RevHireproject.dao.implementation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.example.RevHireproject.config.DBConnection;
import com.example.RevHireproject.dao.ManageJobDAO;
import com.example.RevHireproject.models.Job;
import com.example.RevHireproject.models.Skill;

public class ManageJobDAOImpl implements ManageJobDAO{
	@Override
    public boolean updateJob(Job job) {
        String sql = "UPDATE jobs SET title=?, description=?, experience_required=?, location=?, salary_min=?, salary_max=? WHERE job_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, job.getTitle());
            pstmt.setString(2, job.getDescription());
            pstmt.setInt(3, job.getExperienceRequired());
            pstmt.setString(4, job.getLocation());
            pstmt.setDouble(5, job.getSalaryMin());
            pstmt.setDouble(6, job.getSalaryMax());
            pstmt.setInt(7, job.getJobId());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    @Override
    public boolean updateStatus(int jobId, String status) {
        String sql = "UPDATE jobs SET status = ? WHERE job_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, status);
            pstmt.setInt(2, jobId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    @Override
    public boolean deleteJob(int jobId) {
        String sql = "DELETE FROM jobs WHERE job_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, jobId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    @Override
    public List<Job> getJobsByEmployer(int employerId) {
        List<Job> jobs = new ArrayList<>();
        // Using your specific schema columns
        String sql = "SELECT job_id, title, location, job_type, deadline, status FROM jobs WHERE employer_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, employerId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Job job = new Job();
                    job.setJobId(rs.getInt("job_id"));
                    job.setTitle(rs.getString("title"));
                    job.setLocation(rs.getString("location"));
                    job.setJobType(rs.getString("job_type"));
                    job.setDeadline(rs.getDate("deadline"));
                    job.setStatus(rs.getString("status"));
                    
                    // Don't forget to add the job to the list!
                    jobs.add(job);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching jobs for employer: " + e.getMessage());
        }
        return jobs; // Returns the list (empty or full), never null
    }

    @Override
    public Job getJobById(int jobId) {
        Job job = null;
        String sql = "SELECT * FROM jobs WHERE job_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, jobId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    job = new Job();
                    job.setJobId(rs.getInt("job_id"));
                    job.setEmployerId(rs.getInt("employer_id"));
                    job.setTitle(rs.getString("title"));
                    job.setDescription(rs.getString("description"));
                    job.setExperienceRequired(rs.getInt("experience_required"));
                    job.setEducationRequired(rs.getString("education_required"));
                    job.setLocation(rs.getString("location"));
                    job.setSalaryMin(rs.getDouble("salary_min"));
                    job.setSalaryMax(rs.getDouble("salary_max"));
                    job.setJobType(rs.getString("job_type"));
                    job.setDeadline(rs.getDate("deadline"));
                    job.setStatus(rs.getString("status"));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching job by ID: " + e.getMessage());
        }
        return job;
    }
   @Override
	public List<Skill> getSkillsByJobId(int jobId) {
	    List<Skill> skills = new ArrayList<>();
	    String sql = "SELECT s.skill_id, s.skill_name FROM skills s " +
	                 "JOIN job_skills js ON s.skill_id = js.skill_id WHERE js.job_id = ?";
	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement pstmt = conn.prepareStatement(sql)) {
	        pstmt.setInt(1, jobId);
	        ResultSet rs = pstmt.executeQuery();
	        while (rs.next()) {
	            Skill s = new Skill();
	            s.setSkillId(rs.getInt("skill_id"));
	            s.setSkillName(rs.getString("skill_name"));
	            skills.add(s);
	        }
	    } catch (SQLException e) { e.printStackTrace(); }
	    return skills;
	}
	
	@Override
	public int getOrCreateSkill(String skillName) {
	    String selectSql = "SELECT skill_id FROM skills WHERE UPPER(skill_name) = UPPER(?)";
	    String insertSql = "INSERT INTO skills (skill_name) VALUES (?)";
	    try (Connection conn = DBConnection.getConnection()) {
	        // 1. Check if exists
	        PreparedStatement psSel = conn.prepareStatement(selectSql);
	        psSel.setString(1, skillName);
	        ResultSet rs = psSel.executeQuery();
	        if (rs.next()) return rs.getInt(1);
	
	        // 2. Insert if new
	        PreparedStatement psIns = conn.prepareStatement(insertSql, new String[]{"skill_id"});
	        psIns.setString(1, skillName);
	        psIns.executeUpdate();
	        ResultSet rsIns = psIns.getGeneratedKeys();
	        if (rsIns.next()) return rsIns.getInt(1);
	    } catch (SQLException e) { e.printStackTrace(); }
	    return -1;
	}
	
	@Override
	public boolean addSkillToJob(int jobId, int skillId) {
	    String sql = "INSERT INTO job_skills (job_id, skill_id) VALUES (?, ?)";
	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement pstmt = conn.prepareStatement(sql)) {
	        pstmt.setInt(1, jobId);
	        pstmt.setInt(2, skillId);
	        return pstmt.executeUpdate() > 0;
	    } catch (SQLException e) { return false; } // Likely duplicate
	}
	
	@Override
	public boolean removeSkillFromJob(int jobId, String skillName) {
	    String sql = "DELETE FROM job_skills WHERE job_id = ? AND skill_id = " +
	                 "(SELECT skill_id FROM skills WHERE UPPER(skill_name) = UPPER(?))";
	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement pstmt = conn.prepareStatement(sql)) {
	        pstmt.setInt(1, jobId);
	        pstmt.setString(2, skillName);
	        return pstmt.executeUpdate() > 0;
	    } catch (SQLException e) { e.printStackTrace(); return false; }
	}
    // Include getJobsByEmployer and getJobById logic here...
}

