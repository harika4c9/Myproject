package com.example.RevHireproject.service;

import java.util.List;
import com.example.RevHireproject.dao.JobApplicationDAO;
import com.example.RevHireproject.dao.implementation.JobApplicationDAOImpl;
import com.example.RevHireproject.models.JobApplication;

public class JobApplicationService {
    private JobApplicationDAO applicationDAO = new JobApplicationDAOImpl();
    private JobApplicationDAO jobApplicationDAO = new JobApplicationDAOImpl();


    // 1. Method for Job Seekers to Apply
    public boolean applyForJob(int userId, int jobId, String coverLetter) {
        return applicationDAO.applyForJob(userId, jobId, coverLetter);

    }

    // 2. FIX: Add this method for the Job Seeker Dashboard (Option 3)
    public List<JobApplication> getUserApplications(int userId) {
        return applicationDAO.getApplicationsByUserId(userId);
    }

    // 3. Method for Employer Dashboard (Option 4)
    public List<JobApplication> getApplicationsForEmployer(int employerId) {
        return applicationDAO.getApplicationsForEmployer(employerId);
    }

	public boolean apply(int userId, int jobId) {
		// TODO Auto-generated method stub
		return false;
	}
	public boolean withdrawApplication(int applicationId) {
	    return applicationDAO.updateApplicationStatus(applicationId, "WITHDRAWN");
	}

	public boolean deleteApplication(int applicationId) {
	    return applicationDAO.deleteApplication(applicationId);
	}

	public boolean updateApplicationStatus(int applicationId, String status) {
		boolean updated = applicationDAO.updateApplicationStatus(applicationId, status);

	    if (updated) {
	        JobApplication app = applicationDAO.getApplicationById(applicationId);

	        if (app != null) {
	            NotificationService notificationService = new NotificationService();
	            notificationService.notifyStatusChange(
	                    app.getUserId(),   // job seeker
	                    app.getJobId(),    // job
	                    status             // SHORTLISTED / REJECTED
	            );
	        }
	    }
	    return updated;
	}
	public List<JobApplication> searchApplicantsForEmployer(
	        int employerId,
	        int experience,
	        String skill,
	        String education) {

	    return jobApplicationDAO.searchApplicantsForEmployer(
	            employerId, experience, skill, education);
	}

}