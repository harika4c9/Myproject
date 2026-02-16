package com.example.RevHireproject.dao;

import com.example.RevHireproject.models.Job;
import java.util.List;

public interface JobDAO {
    
    // Create: Add a new job posting
    boolean addJob(Job job);

    // Read: Get a single job by its ID
    Job getJobById(int jobId);

    // Read: Get all available jobs for search
    List<Job> getAllJobs();

    // Read: Filter jobs by employer/company ID
    List<Job> getJobsByEmployerId(int employerId);

    // Update: Modify job details
    boolean updateJob(Job job);

    // Delete: Remove a job posting
    boolean deleteJob(int jobId);
}