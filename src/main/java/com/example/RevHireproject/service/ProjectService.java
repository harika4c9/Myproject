package com.example.RevHireproject.service;

import java.util.List;

import com.example.RevHireproject.dao.ProjectDAO;
import com.example.RevHireproject.dao.implementation.ProjectDAOImpl;
import com.example.RevHireproject.models.Project;

public class ProjectService {

    private ProjectDAO projectDAO = new ProjectDAOImpl();
    private SkillService skillService = new SkillService();

    public boolean addProject(Project project) {

        boolean added = projectDAO.addProject(project);

        if (added) {
            skillService.processProjectTechStack(
                project.getResumeId(),
                project.getTechStack()
            );
        }
        return added;
    }

    public boolean updateProject(Project project) {

        boolean updated = projectDAO.updateProject(project);

        if (updated) {
            skillService.processProjectTechStack(
                project.getResumeId(),
                project.getTechStack()
            );
        }
        return updated;
    }

    public boolean deleteProject(int projectId) {
        return projectDAO.deleteProject(projectId);
    }

    public Project getProject(int id) {
        return projectDAO.getProject(id);
    }

    public List<Project> getProjects(int resumeId) {
        return projectDAO.getProjectsByResume(resumeId);
    }
    
    
}
