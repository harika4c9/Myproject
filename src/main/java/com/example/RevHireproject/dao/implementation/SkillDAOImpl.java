package com.example.RevHireproject.dao.implementation;

import java.sql.*;
import java.util.*;

import com.example.RevHireproject.config.DBConnection;
import com.example.RevHireproject.dao.SkillDAO;
import com.example.RevHireproject.models.Skill;

public class SkillDAOImpl implements SkillDAO {

    @Override
    public List<Skill> getMasterSkills() {
        List<Skill> list = new ArrayList<>();
        String sql = "SELECT skill_id, skill_name FROM skills ORDER BY skill_name";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Skill s = new Skill();
                s.setSkillId(rs.getInt("skill_id"));
                s.setSkillName(rs.getString("skill_name"));
                list.add(s);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

//    @Override
//    public List<Skill> getUserSkills(int resumeId) {
//        List<Skill> list = new ArrayList<>();
//
////        String sql = "SELECT s.skill_id, s.skill_name, rs.experience_level " +
////                "FROM skills s "+"JOIN resume_skills rs ON s.skill_id = rs.skill_id " +
////                "WHERE rs.resume_id = ?";
//        
//        String sql = "SELECT s.skill_id, s.skill_name " +
//                "FROM skills s " +
//                "JOIN resume_skills rs ON s.skill_id = rs.skill_id " +
//                "WHERE rs.resume_id = ?";
//
//
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setInt(1, resumeId);
//            try(ResultSet rs = ps.executeQuery()){
//
//            while (rs.next()) {
//                Skill s = new Skill();
//                s.setSkillId(rs.getInt("skill_id"));
//                s.setSkillName(rs.getString("skill_name"));
//                return list;
//            }
//            }
//        } catch (SQLException e) {
//        	System.err.println("❌ Database Error: Ensure 'experience_level' column exists in resume_skills table.");
//            e.printStackTrace();
//        }
//        return list;
//    }
//
    
    
    @Override
    public List<Skill> getUserSkills(int resumeId) {
        List<Skill> list = new ArrayList<>();

        String sql = "SELECT s.skill_id, s.skill_name " +
                     "FROM skills s " +
                     "JOIN resume_skills rs ON s.skill_id = rs.skill_id " +
                     "WHERE rs.resume_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, resumeId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Skill s = new Skill();
                    s.setSkillId(rs.getInt("skill_id"));
                    s.setSkillName(rs.getString("skill_name"));
                    list.add(s); // ✅ important
                }
            }

        } catch (SQLException e) {
            System.err.println("❌ Database Error while fetching skills");
            e.printStackTrace();
        }

        return list;
    }

    
    
    
    
   @Override
	public boolean addSkillToResume(int resumeId, int skillId) {
	
	    String sql = """
	        INSERT INTO resume_skills (resume_id, skill_id)
	              SELECT ?, ?   FROM dual
        WHERE NOT EXISTS (
            SELECT 1 FROM resume_skills   WHERE resume_id = ? AND skill_id = ?  )""";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, resumeId);  
        ps.setInt(2, skillId);
        ps.setInt(3, resumeId);
       ps.setInt(4, skillId);
        ps.executeUpdate();
        return true;	
        } catch (Exception e) {
        	e.printStackTrace();
    }	    return false;
	   }
    @Override
    public boolean addCustomSkill(int resumeId, String skillName) {
       
        String insertSkill = "INSERT INTO skills (skill_id, skill_name) VALUES (skills_seq.NEXTVAL, ?)";
        String getSkillId = "SELECT skill_id FROM skills WHERE skill_name = ?";

        try (Connection con = DBConnection.getConnection()) {

            // Insert into SKILLS
            try (PreparedStatement ps = con.prepareStatement(insertSkill)) {
                ps.setString(1, skillName.toLowerCase());
                ps.executeUpdate();
            }

            // Fetch skill_id
            int skillId = -1;
            try (PreparedStatement ps = con.prepareStatement(getSkillId)) {
                ps.setString(1, skillName.toLowerCase());
                ResultSet rs = ps.executeQuery();
                if (rs.next()) skillId = rs.getInt(1);
            }

            if (skillId != -1) {
                return addSkillToResume(resumeId, skillId);
            }
        } catch (SQLException e) { // Catch SQL specific errors
            System.err.println("❌ Database Error: " + e.getMessage());
            // Do NOT just print stack trace; return false so the UI knows it failed
            return false;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteSkill(int resumeId, int skillId) {
        String sql = "DELETE FROM resume_skills WHERE resume_id = ? AND skill_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, resumeId);
            ps.setInt(2, skillId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    @Override
    public int findOrInsertSkill(String skillName) {

        String selectSql = "SELECT skill_id FROM skills WHERE LOWER(skill_name) = LOWER(?)";
        String insertSql = "INSERT INTO skills (skill_id, skill_name) VALUES (skills_seq.NEXTVAL, ?)";

        try (Connection con = DBConnection.getConnection()) {

            // 1️⃣ Check if skill already exists
            try (PreparedStatement ps = con.prepareStatement(selectSql)) {
                ps.setString(1, skillName.trim().toLowerCase());
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    return rs.getInt("skill_id");
                }
            }

            // 2️⃣ Insert new skill
            try (PreparedStatement ps = con.prepareStatement(insertSql)) {
                ps.setString(1, skillName.trim().toLowerCase());
                ps.executeUpdate();
            }

            // 3️⃣ Fetch newly inserted skill id
            try (PreparedStatement ps = con.prepareStatement(selectSql)) {
                ps.setString(1, skillName.trim().toLowerCase());
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    return rs.getInt("skill_id");
                }
            }

        } catch (SQLException e) {
        	System.err.println("❌ Error using skills_seq: " + e.getMessage());
            return -1; // Return -1 to signal failure
        }

        return -1;
    }

    @Override
    public boolean addSkillToResumeWithLevel(int resumeId, int skillId, String level) {
        // Note: This assumes your resume_skills table has an 'experience_level' column
        String sql = "INSERT INTO resume_skills (resume_id, skill_id, experience_level) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, resumeId);
            ps.setInt(2, skillId);
            ps.setString(3, level);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            // If it fails, maybe the skill already exists; try an UPDATE instead?
            return false;
        }
    }

    @Override
    public boolean deleteSkillByName(int resumeId, String skillName) {
        String sql = """
            DELETE FROM resume_skills 
            WHERE resume_id = ? AND skill_id = (SELECT skill_id FROM skills WHERE LOWER(skill_name) = LOWER(?))
        """;
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, resumeId);
            ps.setString(2, skillName.trim());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

}
