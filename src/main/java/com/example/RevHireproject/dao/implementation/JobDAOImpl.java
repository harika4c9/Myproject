package com.example.RevHireproject.dao.implementation;

import com.example.RevHireproject.config.DBConnection;
import com.example.RevHireproject.dao.JobDAO;
import com.example.RevHireproject.models.Job;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JobDAOImpl implements JobDAO {

    @Override
    public List<Job> getJobsByEmployerId(int employerId) {
        List<Job> jobs = new ArrayList<>();
        // Match these column names exactly to your Oracle table schema
        String sql = "SELECT job_id, title, status, deadline, location FROM jobs WHERE employer_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, employerId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Job job = new Job();
                    job.setJobId(rs.getInt("job_id"));
                    job.setTitle(rs.getString("title"));
                    job.setStatus(rs.getString("status"));
                    job.setDeadline(rs.getDate("deadline"));
                    job.setLocation(rs.getString("location"));
                    jobs.add(job);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return jobs;
    }

    @Override
    public Job getJobById(int jobId) {
        String sql = "SELECT * FROM jobs WHERE job_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, jobId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Job job = new Job();
                    job.setJobId(rs.getInt("job_id"));
                    job.setTitle(rs.getString("title"));
                    job.setDescription(rs.getString("description"));
                    job.setSalaryMin(rs.getDouble("salary_min"));
                    job.setSalaryMax(rs.getDouble("salary_max"));
                    job.setExperienceRequired(rs.getInt("experience_required"));
                    job.setDeadline(rs.getDate("deadline"));
                    return job;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean deleteJob(int jobId) {
        String sql = "DELETE FROM jobs WHERE job_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, jobId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // You should also implement updateJob using: 
    // "UPDATE jobs SET title = ?, description = ? ... WHERE job_id = ?"
    @Override
    public boolean updateJob(Job updatedJob) {
        String sql = "UPDATE jobs SET title = ?, description = ?, salary_min = ?, salary_max = ?, deadline = ? WHERE job_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, updatedJob.getTitle());
            pstmt.setString(2, updatedJob.getDescription());
            pstmt.setDouble(3, updatedJob.getSalaryMin());
            pstmt.setDouble(4, updatedJob.getSalaryMax());
            pstmt.setDate(5, (Date) updatedJob.getDeadline());
            pstmt.setInt(6, updatedJob.getJobId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean addJob(Job job) {
        // Since you have a separate PostJobDAOImpl for adding, 
        // you can either move that logic here or leave this empty.
        return false; 
    }

    @Override
public List<Job> getAllJobs() {
    List<Job> jobs = new ArrayList<>();
    // JOINing with employer_profile to get the company_name
    String sql = "SELECT j.*, e.company_name " +
                 "FROM jobs j " +
                 "JOIN employer_profile e ON j.employer_id = e.user_id " +
                 "WHERE j.status = 'OPEN'"; 

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql);
         ResultSet rs = pstmt.executeQuery()) {
        
        while (rs.next()) {
            Job job = new Job();
            job.setJobId(rs.getInt("job_id"));
            job.setTitle(rs.getString("title"));
            job.setLocation(rs.getString("location"));
            job.setJobType(rs.getString("job_type"));
            // We set the company name (ensure you update the Job model below)
            //job.setCompanyName(rs.getString("company_name")); 
            jobs.add(job);
        }
    } catch (SQLException e) {
        System.err.println("Error fetching all jobs: " + e.getMessage());
    }
    return jobs;
}
}