package com.example.RevHireproject.dao;

public interface ResumeDAO {

	/**
     * Checks if a resume record already exists for the given user.
     */
    boolean resumeExists(int userId);

    /**
     * Creates a new resume record for the given user.
     */
    int createAndReturnId(int userId);
    int getResumeIdByUser(int userId);
}
