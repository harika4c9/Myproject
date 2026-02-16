package com.example.RevHireproject.service;

import com.example.RevHireproject.dao.JobSeekerProfileDAO;
import com.example.RevHireproject.dao.implementation.JobSeekerProfileDAOImpl;
import com.example.RevHireproject.models.JobSeekerProfile; 

public class JobSeekerProfileService {
    
    private JobSeekerProfileDAO profileDAO = new JobSeekerProfileDAOImpl();

 // Match the name used in managePersonalDetails
    public JobSeekerProfile getProfileByUserId(int userId) {
        return profileDAO.findByUserId(userId);
    }

    // Match the name used in createProfileFlow
    public boolean createProfile(JobSeekerProfile profile) {
        return profileDAO.save(profile);
    }

    // Match the name used in update switch case
    public boolean updateProfile(JobSeekerProfile profile) {
        return profileDAO.update(profile);
    }
}