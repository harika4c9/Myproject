package com.example.RevHireproject.dao;

import com.example.RevHireproject.models.Experience;
import java.util.List;

public interface ExperienceDAO {
	List<Experience> getExperienceByResumeId(int resumeId);
    boolean addExperience(Experience exp);
    boolean updateExperience(Experience exp);
    boolean deleteExperience(int experienceId);
}