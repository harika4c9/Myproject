package com.example.RevHireproject.service;


import com.example.RevHireproject.dao.JobSeekerProfileSkillDAO;
import com.example.RevHireproject.dao.implementation.JobSeekerProfileSkillDAOImpl;
import com.example.RevHireproject.models.JobSeekerProfileSkill; 

public class JobSeekerProfileSkillService {
    
    // 2. Point the Interface to the Implementation class
    private JobSeekerProfileSkillDAO profileDAO = new JobSeekerProfileSkillDAOImpl();

    public boolean updateProfile(JobSeekerProfileSkill profile) {
        return profileDAO.saveOrUpdateProfile(profile);
    }

    public JobSeekerProfileSkill getProfile(int userId) {
        return profileDAO.getProfileByUserId(userId);
    }
}