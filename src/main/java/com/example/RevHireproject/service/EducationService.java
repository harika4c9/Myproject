package com.example.RevHireproject.service;
import com.example.RevHireproject.dao.implementation.EducationDAOImpl;
import com.example.RevHireproject.dao.EducationDAO;
import com.example.RevHireproject.models.Education;
import java.util.List;
public class EducationService {
	    // Inject the DAO implementation
		private EducationDAO educationDAO = new EducationDAOImpl();
		private ResumeService resumeService = new ResumeService();

		public boolean addEducation(Education edu) {
	        // 1. Ensure resume exists and get the ID
	        int resumeId = resumeService.ensureResumeExists(edu.getUserId());
	        
	        if (resumeId != -1) {
	            // 2. Set the FK on the model before saving
	            edu.setResumeId(resumeId); 
	            return educationDAO.addEducation(edu);
	        }
	        return false;
	    }

	    public List<Education> getEducationByUserId(int userId) {
	        return educationDAO.getEducationByUserId(userId);
	    }
	    public boolean updateEducation(Education edu) {
	        return educationDAO.updateEducation(edu);
	    }

	    public boolean deleteEducation(int educationId) {
	        return educationDAO.deleteEducation(educationId);
	    }
	} 