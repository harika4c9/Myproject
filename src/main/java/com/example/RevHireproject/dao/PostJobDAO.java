package com.example.RevHireproject.dao;

import com.example.RevHireproject.models.Job;

public interface PostJobDAO {
	int saveJobAndReturnId(Job job); // Changed from boolean to get ID
    int getOrCreateSkill(String skillName);
    boolean linkSkillToJob(int jobId, int skillId);
}
