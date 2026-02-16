package com.example.RevHireproject.dao;

import com.example.RevHireproject.models.EmployerProfile;

public interface EmployerDAO {
    boolean saveOrUpdateProfile(EmployerProfile profile);
    EmployerProfile getProfileByUserId(int userId);
}
