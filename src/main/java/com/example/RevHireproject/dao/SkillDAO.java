package com.example.RevHireproject.dao;

import java.util.List;

import com.example.RevHireproject.models.Skill;

public interface SkillDAO {
	 List<Skill> getMasterSkills();

	    List<Skill> getUserSkills(int resumeId);

	    boolean addSkillToResume(int resumeId, int skillId);

	    boolean addCustomSkill(int resumeId, String skillName);

	    boolean deleteSkill(int resumeId, int skillId);
	    int findOrInsertSkill(String skillName);
	    boolean addSkillToResumeWithLevel(int resumeId, int skillId, String level);
	    boolean deleteSkillByName(int resumeId, String skillName); 
}
