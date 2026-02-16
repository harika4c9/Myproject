package com.example.RevHireproject.dao;

import java.util.List;

import com.example.RevHireproject.models.Project;

public interface ProjectDAO {

    boolean addProject(Project project);

    boolean updateProject(Project project);

    boolean deleteProject(int projectId);

    Project getProject(int projectId);

    List<Project> getProjectsByResume(int resumeId);
}
