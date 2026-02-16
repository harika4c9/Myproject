package com.example.RevHireproject.dao;
import com.example.RevHireproject.models.JobSeekerProfileSkill;
public interface JobSeekerProfileSkillDAO {
    boolean saveOrUpdateProfile(JobSeekerProfileSkill profile);
    JobSeekerProfileSkill getProfileByUserId(int userId);
}