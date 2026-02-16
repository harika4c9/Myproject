package com.example.RevHireproject.dao.implementation;

import java.sql.*;
import java.util.*;

import com.example.RevHireproject.config.DBConnection;
import com.example.RevHireproject.dao.ProjectDAO;
import com.example.RevHireproject.models.Project;

public class ProjectDAOImpl implements ProjectDAO {

    @Override
    public boolean addProject(Project p) {

        String sql = """
            INSERT INTO projects (resume_id, title, description, tech_stack)
            VALUES (?, ?, ?, ?)
        """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, p.getResumeId());
            ps.setString(2, p.getTitle());
            ps.setString(3, p.getDescription());
            ps.setString(4, p.getTechStack());
            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean updateProject(Project p) {

        String sql = """
            UPDATE projects
            SET title = ?, description = ?, tech_stack = ?
            WHERE project_id = ?
        """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getTitle());
            ps.setString(2, p.getDescription());
            ps.setString(3, p.getTechStack());
            ps.setInt(4, p.getProjectId());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteProject(int projectId) {

        String sql = "DELETE FROM projects WHERE project_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, projectId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Project getProject(int projectId) {

        String sql = "SELECT * FROM projects WHERE project_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, projectId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Project p = new Project();
                p.setProjectId(rs.getInt("project_id"));
                p.setResumeId(rs.getInt("resume_id"));
                p.setTitle(rs.getString("title"));
                p.setDescription(rs.getString("description"));
                p.setTechStack(rs.getString("tech_stack"));
                return p;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Project> getProjectsByResume(int resumeId) {

        List<Project> list = new ArrayList<>();
        String sql = "SELECT * FROM projects WHERE resume_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, resumeId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Project p = new Project();
                p.setProjectId(rs.getInt("project_id"));
                p.setTitle(rs.getString("title"));
                p.setTechStack(rs.getString("tech_stack"));
                list.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
