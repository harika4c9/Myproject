package com.example.RevHireproject.service;

import com.example.RevHireproject.dao.implementation.PostJobDAOImpl;
import com.example.RevHireproject.models.Job;
public class PostJobService {
	private PostJobDAOImpl jobDAO = new PostJobDAOImpl();

	public int postNewJobAndReturnId(Job job) {
        return jobDAO.saveJobAndReturnId(job);
    }

    public void addSkillToJob(int jobId, String skillName) {
        if (skillName == null || skillName.isEmpty()) return;
        
        // Step 1: Get ID from Master Skill list or create it if it's "custom"
        int skillId = jobDAO.getOrCreateSkill(skillName);
        
        // Step 2: Link that ID to the Job
        if (skillId != -1) {
            jobDAO.linkSkillToJob(jobId, skillId);
        }
    }
}