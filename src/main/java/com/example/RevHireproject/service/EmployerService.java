package com.example.RevHireproject.service;

import com.example.RevHireproject.dao.EmployerDAO;
import com.example.RevHireproject.dao.implementation.EmployerDAOImpl;
import com.example.RevHireproject.models.EmployerProfile;

public class EmployerService {
    private EmployerDAO employerDAO = new EmployerDAOImpl();

    public boolean updateProfile(EmployerProfile profile) {
        return employerDAO.saveOrUpdateProfile(profile);
    }

    public EmployerProfile getProfile(int userId) {
        return employerDAO.getProfileByUserId(userId);
    }
}