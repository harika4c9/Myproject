package com.example.RevHireproject.dao.implementation;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.example.RevHireproject.config.DBConnection;
import com.example.RevHireproject.dao.JobApplicationDAO;
import com.example.RevHireproject.models.JobApplication;

public class JobApplicationDAOImpl implements JobApplicationDAO {

	public boolean applyForJob(int userId, int jobId, String coverLetter) {
        // Use an INSERT statement to save the application to the database
        String sql = "INSERT INTO job_applications (job_id, user_id, cover_letter) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, jobId);
            pstmt.setInt(2, userId);
            pstmt.setString(3, coverLetter);
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error applying for job: " + e.getMessage());
            return false;
        }
    }

    /**
     * Seeker Logic: Get all applications submitted by a specific user.
     */
    @Override
    public List<JobApplication> getApplicationsByUserId(int userId) {
        List<JobApplication> apps = new ArrayList<>();
        String sql = "SELECT * FROM job_applications WHERE user_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, userId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    apps.add(mapResultSetToApplication(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        }
        return apps;
    }

    /**
     * Seeker Logic: Withdraw an application.
     */
    @Override
    public boolean withdrawApplication(int applicationId, String reason) {
        String sql = "UPDATE job_applications SET status = 'WITHDRAWN', withdrawal_reason = ? WHERE application_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, reason);
            pstmt.setInt(2, applicationId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Employer Logic: Get all applications for jobs posted by this employer.
     */
    @Override
    public List<JobApplication> getApplicationsForEmployer(int employerId) {
        List<JobApplication> apps = new ArrayList<>();
        // JOINS job_applications with jobs to filter by employer_id
        String sql = "SELECT a.* FROM job_applications a " +
                     "JOIN jobs j ON a.job_id = j.job_id " +
                     "WHERE j.employer_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, employerId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    apps.add(mapResultSetToApplication(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching employer applications: " + e.getMessage());
        }
        return apps;
    }

    /**
     * Helper method to reduce code duplication when reading from ResultSet.
     */
    private JobApplication mapResultSetToApplication(ResultSet rs) throws SQLException {
        JobApplication app = new JobApplication();
        app.setApplicationId(rs.getInt("application_id"));
        app.setJobId(rs.getInt("job_id"));
        app.setUserId(rs.getInt("user_id"));
        app.setStatus(rs.getString("status"));
        app.setCoverLetter(rs.getString("cover_letter"));
        app.setAppliedAt(rs.getTimestamp("applied_at"));
        return app;
    }
    @Override
    public boolean updateApplicationStatus(int applicationId, String status) {
        String sql = "UPDATE job_applications SET status = ? WHERE application_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, applicationId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteApplication(int applicationId) {
        String sql = "DELETE FROM job_applications WHERE application_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, applicationId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    @Override
   public JobApplication getApplicationById(int applicationId) {
        String sql = "SELECT application_id, user_id, job_id FROM job_applications WHERE application_id = ?";

        try (Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {
           ps.setInt(1, applicationId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                JobApplication app = new JobApplication();
                app.setApplicationId(rs.getInt("application_id"));
                app.setUserId(rs.getInt("user_id"));
                app.setJobId(rs.getInt("job_id"));
               return app;
            }
                    } catch (Exception e) {
            e.printStackTrace();
        }
       return null;
   }
    @Override
	public List<JobApplication> searchApplicantsForEmployer(
	        int employerId,
	        int experience,
	        String skill,
	        String education) {
	
	    List<JobApplication> list = new ArrayList<>();
	
	    StringBuilder sql = new StringBuilder(
	        "SELECT DISTINCT a.APPLICATION_ID, a.USER_ID, " +
	        "jsp.TOTAL_EXPERIENCE, j.EDUCATION_REQUIRED " +
	        "FROM JOB_APPLICATIONS a " +
	        "JOIN JOBS j ON a.JOB_ID = j.JOB_ID " +
	        "JOIN JOB_SEEKER_PROFILE jsp ON a.USER_ID = jsp.USER_ID "
	    );
	
	    // 🔥 Only join resume tables if skill filter is used
	    if (skill != null && !skill.equalsIgnoreCase("NA")) {
	        sql.append(
	            "JOIN RESUME r ON jsp.USER_ID = r.USER_ID " +
	            "JOIN RESUME_SKILLS rs ON r.RESUME_ID = rs.RESUME_ID " +
	            "JOIN SKILLS s ON rs.SKILL_ID = s.SKILL_ID "
	        );
	    }
	
	    sql.append(" WHERE j.EMPLOYER_ID = ? ");
	
	    // Experience filter
	    if (experience > 0) {
	        sql.append(" AND jsp.TOTAL_EXPERIENCE >= ? ");
	    }
	
	    // Skill filter
	    if (skill != null && !skill.equalsIgnoreCase("NA")) {
	        sql.append(" AND LOWER(s.SKILL_NAME) = LOWER(?) ");
	    }
	
	    // Education filter
	    if (education != null && !education.equalsIgnoreCase("NA")) {
	        sql.append(" AND LOWER(j.EDUCATION_REQUIRED) = LOWER(?) ");
	    }
	
	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql.toString())) {
	
	        int index = 1;
	
	        ps.setInt(index++, employerId);
	
	        if (experience > 0) {
	            ps.setInt(index++, experience);
	        }
	
	        if (skill != null && !skill.equalsIgnoreCase("NA")) {
	            ps.setString(index++, skill.trim());
	        }
	
	        if (education != null && !education.equalsIgnoreCase("NA")) {
	            ps.setString(index++, education.trim());
	        }
	
	        ResultSet rs = ps.executeQuery();
	
	        while (rs.next()) {
	
	            JobApplication app = new JobApplication();
	            app.setApplicationId(rs.getInt("APPLICATION_ID"));
	            app.setUserId(rs.getInt("USER_ID"));
	            app.setExperience(rs.getInt("TOTAL_EXPERIENCE"));
	            app.setEducation(rs.getString("EDUCATION_REQUIRED"));
	
	            list.add(app);
	        }
	
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	
	    return list;
	}



//    @Override
//	public List<JobApplication> searchApplicantsForEmployer(
//	        int employerId,
//	        int experience,
//	        String skill,
//	        String education) {
//	
//	    List<JobApplication> list = new ArrayList<>();
//	
//	    StringBuilder sql = new StringBuilder(
//	        "SELECT DISTINCT a.APPLICATION_ID, a.USER_ID, " +
//	        "jsp.TOTAL_EXPERIENCE, j.EDUCATION_REQUIRED " +
//	        "FROM JOB_APPLICATIONS a " +
//	        "JOIN JOBS j ON a.JOB_ID = j.JOB_ID " +
//	        "JOIN JOB_SEEKER_PROFILE jsp ON a.USER_ID = jsp.USER_ID " +
//	        "LEFT JOIN RESUME r ON jsp.USER_ID = r.USER_ID " +
//	        "LEFT JOIN RESUME_SKILLS rs ON r.RESUME_ID = rs.RESUME_ID " +
//	        "LEFT JOIN SKILLS s ON rs.SKILL_ID = s.SKILL_ID " +
//	        "WHERE j.EMPLOYER_ID = ? "
//	    );
//	
//	    // Dynamic Filters
//	    if (experience > 0) {
//	        sql.append(" AND jsp.TOTAL_EXPERIENCE >= ? ");
//	    }
//	
//	    if (!skill.equalsIgnoreCase("NA")) {
//	        sql.append(" AND LOWER(s.SKILL_NAME) = LOWER(?) ");
//	    }
//	
//	    if (!education.equalsIgnoreCase("NA")) {
//	        sql.append(" AND LOWER(j.EDUCATION_REQUIRED) = LOWER(?) ");
//	    }
//	
//	    try (Connection conn = DBConnection.getConnection();
//	         PreparedStatement ps = conn.prepareStatement(sql.toString())) {
//	
//	        int index = 1;
//	
//	        // 1️⃣ Employer ID (always)
//	        ps.setInt(index++, employerId);
//	
//	        // 2️⃣ Experience
//	        if (experience > 0) {
//	            ps.setInt(index++, experience);
//	        }
//	
//	        // 3️⃣ Skill
//	        if (!skill.equalsIgnoreCase("NA")) {
//	            ps.setString(index++, skill);
//	        }
//	
//	        // 4️⃣ Education
//	        if (!education.equalsIgnoreCase("NA")) {
//	            ps.setString(index++, education);
//	        }
//	
//	        ResultSet rs = ps.executeQuery();
//	
//	        while (rs.next()) {
//	
//	            JobApplication app = new JobApplication();
//	
//	            app.setApplicationId(rs.getInt("APPLICATION_ID"));
//	            app.setUserId(rs.getInt("USER_ID"));
//	            app.setExperience(rs.getInt("TOTAL_EXPERIENCE"));
//	            app.setEducation(rs.getString("EDUCATION_REQUIRED"));
//	
//	            list.add(app);
//	        }
//	
//	    } catch (Exception e) {
//	        e.printStackTrace();
//	    }
//	
//	    return list;
//	}


}
    