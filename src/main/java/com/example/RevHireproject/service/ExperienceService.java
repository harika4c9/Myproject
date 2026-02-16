package com.example.RevHireproject.service;

import com.example.RevHireproject.dao.implementation.ExperienceDAOImpl;
import com.example.RevHireproject.models.Experience;

import java.util.List;

public class ExperienceService {
    private ExperienceDAOImpl expDAO = new ExperienceDAOImpl();

    public List<Experience> getExperienceList(int resumeId) {
        return expDAO.getExperienceByResumeId(resumeId);
    }

    public boolean addWorkHistory(Experience exp) {
        return expDAO.addExperience(exp);
    }

    public boolean updateWorkHistory(Experience exp) {
        return expDAO.updateExperience(exp);
    }

    public boolean removeExperience(int expId) {
        return expDAO.deleteExperience(expId);
    }
}