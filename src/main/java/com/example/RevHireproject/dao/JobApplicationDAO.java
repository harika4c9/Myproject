package com.example.RevHireproject.dao;

import java.util.List;

import com.example.RevHireproject.models.JobApplication;

public interface JobApplicationDAO {
	boolean applyForJob(int userId, int jobId, String coverLetter);
    List<JobApplication> getApplicationsByUserId(int userId);
    boolean withdrawApplication(int applicationId, String reason);
    List<JobApplication> getApplicationsForEmployer(int employerId);
    boolean updateApplicationStatus(int applicationId, String status);
    boolean deleteApplication(int applicationId);
    JobApplication getApplicationById(int applicationId);
    List<JobApplication> searchApplicantsForEmployer(
            int employerId,
            int experience,
            String skill,
            String education);

}
