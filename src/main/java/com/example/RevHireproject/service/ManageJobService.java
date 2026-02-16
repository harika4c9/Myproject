package com.example.RevHireproject.service;

import java.util.List;

import com.example.RevHireproject.dao.ManageJobDAO;
import com.example.RevHireproject.dao.implementation.ManageJobDAOImpl;
import com.example.RevHireproject.models.Job;
import com.example.RevHireproject.models.Skill;

public class ManageJobService {
	private ManageJobDAO jobDAO = new ManageJobDAOImpl();

	public List<Job> getEmployerJobs(int empId) { return jobDAO.getJobsByEmployer(empId); }
    public boolean editJob(Job job) { return jobDAO.updateJob(job); }
    public boolean closeJob(int jobId) { return jobDAO.updateStatus(jobId, "CLOSED"); }
    public boolean removeJob(int jobId) { return jobDAO.deleteJob(jobId); }

    // Skill logic
    public List<Skill> getJobSkills(int jobId) { return jobDAO.getSkillsByJobId(jobId); }
    
    public void addSkill(int jobId, String skillName) {
        int skillId = jobDAO.getOrCreateSkill(skillName);
        if (skillId != -1) jobDAO.addSkillToJob(jobId, skillId);
    }

    public boolean removeSkill(int jobId, String skillName) {
        return jobDAO.removeSkillFromJob(jobId, skillName);
    }
    public Job getJobById(int jobId) { 
        return jobDAO.getJobById(jobId); 
    }
    
}

