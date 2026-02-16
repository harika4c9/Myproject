package com.example.RevHireproject.dao;

import com.example.RevHireproject.models.User;

public interface UserDAO 
{
	//checks if registration successfull
    boolean registerUser(User user);

    // credentials match, null otherwise
    User loginUser(String email, String password);
    
    boolean emailExists(String email);
    // For forgot password logic
    String getSecurityQuestion(String email);
    boolean validateSecurityAnswer(String email, String answer);
    boolean updatePassword(String email, String newPassword);
}
