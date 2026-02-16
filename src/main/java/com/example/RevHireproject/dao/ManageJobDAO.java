package com.example.RevHireproject.dao;

import java.util.List;

import com.example.RevHireproject.models.Job;
import com.example.RevHireproject.models.Skill;

public interface ManageJobDAO {
	List<Job> getJobsByEmployer(int employerId);
    Job getJobById(int jobId);
    boolean updateJob(Job job);           // For General Edits
    boolean updateStatus(int jobId, String status); // For Closing
    boolean deleteJob(int jobId);
    List<Skill> getSkillsByJobId(int jobId);
    int getOrCreateSkill(String skillName);
    boolean addSkillToJob(int jobId, int skillId);
    boolean removeSkillFromJob(int jobId, String skillName);
}
