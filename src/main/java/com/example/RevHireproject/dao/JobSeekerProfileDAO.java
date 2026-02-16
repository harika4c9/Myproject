package com.example.RevHireproject.dao;
import com.example.RevHireproject.models.JobSeekerProfile;

public interface JobSeekerProfileDAO {
	boolean save(JobSeekerProfile profile);
    JobSeekerProfile findByUserId(int userId);
    boolean update(JobSeekerProfile profile);
}
