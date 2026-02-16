package com.example.RevHireproject.service;

import java.util.List;
import com.example.RevHireproject.dao.SkillDAO;
import com.example.RevHireproject.dao.implementation.SkillDAOImpl;
import com.example.RevHireproject.models.Skill;

public class SkillService {

    private SkillDAO dao = new SkillDAOImpl();

    public List<Skill> getMasterList() {
        return dao.getMasterSkills();
    }

    public List<Skill> getUserSkills(int resumeId) {
        return dao.getUserSkills(resumeId);
    }

    public void addExistingSkills(int resumeId, String[] ids) {
        for (String id : ids) {
            dao.addSkillToResume(resumeId, Integer.parseInt(id.trim()));
        }
    }

    public boolean addCustomSkill(int resumeId, String name) {
        return dao.addCustomSkill(resumeId, name);
    }

    public boolean deleteSkill(int resumeId, int skillId) {
        return dao.deleteSkill(resumeId, skillId);
    }
    
    public void processProjectTechStack(int resumeId, String techStack) {

        if (techStack == null || techStack.isBlank()) return;

        String[] skills = techStack.split(",");

        for (String skillName : skills) {
            String trimmed = skillName.trim();

            if (!trimmed.isEmpty()) {
                int skillId = dao.findOrInsertSkill(trimmed);
                dao.addSkillToResume(resumeId, skillId);
            }
        }
    }

    public List<Skill> getSkillsByResumeId(int resumeId) {
        return dao.getUserSkills(resumeId);
    }

    public boolean addSkill(int resumeId, String name, String level) {
        int skillId = dao.findOrInsertSkill(name);
        if (skillId != -1) {
            return dao.addSkillToResume(resumeId, skillId);
        }
        return false; 
    }
    
    public boolean deleteSkill(int resumeId, String skillName) {
        return dao.deleteSkillByName(resumeId, skillName);
    }
}
