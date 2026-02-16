package com.example.RevHireproject.service;

import com.example.RevHireproject.dao.ResumeDAO;
import com.example.RevHireproject.dao.implementation.ResumeDAOImpl;

public class ResumeService {

	private ResumeDAO resumeDAO = new ResumeDAOImpl();

    // Checks if resume exists; if not, creates it.
	public boolean prepareResume(int userId) {
        // We use ensureResumeExists; if it returns anything other than -1, it worked!
        return ensureResumeExists(userId) != -1;
    }
	public int ensureResumeExists(int userId) {
        // Check if it already exists
        int existingId = resumeDAO.getResumeIdByUser(userId);
        
        if (existingId != -1) {
            return existingId;
        }
        
        // If not, create it and return the new ID
        return resumeDAO.createAndReturnId(userId);
    }
	 public int getResumeIdByUserId(int userId) {
	        return resumeDAO.getResumeIdByUser(userId);
	    }

	    public int createResume(int userId) {
	        return resumeDAO.createAndReturnId(userId);
	    }
	
}
