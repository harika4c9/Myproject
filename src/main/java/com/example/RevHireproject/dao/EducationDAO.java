package com.example.RevHireproject.dao;

import com.example.RevHireproject.models.Education;
import java.util.List;

public interface EducationDAO {
    
    /**
     * Adds a new education record (e.g., Degree, University, Year).
     */
    boolean addEducation(Education education);

    /**
     * Retrieves all education records for a specific user.
     */
    List<Education> getEducationByUserId(int userId);

    /**
     * Updates an existing education record (e.g., updating a GPA).
     */
    boolean updateEducation(Education education);

    /**
     * Deletes a specific education entry by its unique ID.
     */
    boolean deleteEducation(int educationId);

    /**
     * Retrieves a single education record by its primary key.
     */
}