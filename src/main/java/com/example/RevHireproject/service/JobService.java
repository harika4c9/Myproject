package com.example.RevHireproject.service;
import com.example.RevHireproject.dao.JobDAO;
import com.example.RevHireproject.dao.implementation.JobDAOImpl;
import com.example.RevHireproject.models.Job;
import java.util.List;

public class JobService {
	
	private JobDAO jobDAO = new JobDAOImpl();
    
    
	// 1. Align with JobDAO.getJobsByEmployerId
    public List<Job> getEmployerJobs(int employerId) {
        return jobDAO.getJobsByEmployerId(employerId);
    }

    // 2. Align with JobDAO.getJobById
    public Job getJobById(int jobId) {
        return jobDAO.getJobById(jobId);
    }

    // 3. Align with JobDAO.updateJob
    public boolean updateJob(Job job) {
        return jobDAO.updateJob(job);
    }

    // 4. Align with JobDAO.deleteJob
    public boolean removeJob(int jobId) {
        return jobDAO.deleteJob(jobId);
    }

    // 5. Special logic for "Closing" a job 
    // Usually uses updateJob but forces the status to "CLOSED"
    public boolean closeJob(int jobId) {
        Job job = jobDAO.getJobById(jobId);
        if (job != null) {
            job.setStatus("CLOSED");
            return jobDAO.updateJob(job);
        }
        return false;
    }

    // 6. Align with JobDAO.getAllJobs
   public List<Job> searchJobs(String keyword) {
    List<Job> allJobs = jobDAO.getAllJobs();
    
    if (keyword == null || keyword.trim().isEmpty()) {
        return allJobs;
    }

    String lowerKeyword = keyword.toLowerCase();
    List<Job> filteredJobs = new java.util.ArrayList<>();
    
    for (Job job : allJobs) {
        // Multi-keyword filter
        boolean matchesTitle = job.getTitle() != null && job.getTitle().toLowerCase().contains(lowerKeyword);
        boolean matchesLocation = job.getLocation() != null && job.getLocation().toLowerCase().contains(lowerKeyword);
        boolean matchesCompany = job.getCompanyName() != null && job.getCompanyName().toString().toLowerCase().contains(lowerKeyword);

        if (matchesTitle || matchesLocation || matchesCompany) {
            filteredJobs.add(job);
        }
    }
    return filteredJobs;
}
}