package com.example.RevHireproject.dao.implementation;

import com.example.RevHireproject.config.DBConnection;
import com.example.RevHireproject.dao.EmployerDAO;
import com.example.RevHireproject.models.EmployerProfile;
import java.sql.*;

public class EmployerDAOImpl implements EmployerDAO {

    @Override
    public boolean saveOrUpdateProfile(EmployerProfile profile) {
        // Oracle MERGE statement is perfect for "Save or Update"
        String sql = "MERGE INTO employer_profile e " +
                     "USING (SELECT ? as user_id FROM dual) src " +
                     "ON (e.user_id = src.user_id) " +
                     "WHEN MATCHED THEN " +
                     "  UPDATE SET company_name=?, industry=?, company_size=?, description=?, website=?, location=? " +
                     "WHEN NOT MATCHED THEN " +
                     "  INSERT (user_id, company_name, industry, company_size, description, website, location) " +
                     "  VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, profile.getUserId());
            // For Update
            pstmt.setString(2, profile.getCompanyName());
            pstmt.setString(3, profile.getIndustry());
            pstmt.setInt(4, profile.getCompanySize());
            pstmt.setString(5, profile.getDescription());
            pstmt.setString(6, profile.getWebsite());
            pstmt.setString(7, profile.getLocation());
            // For Insert
            pstmt.setInt(8, profile.getUserId());
            pstmt.setString(9, profile.getCompanyName());
            pstmt.setString(10, profile.getIndustry());
            pstmt.setInt(11, profile.getCompanySize());
            pstmt.setString(12, profile.getDescription());
            pstmt.setString(13, profile.getWebsite());
            pstmt.setString(14, profile.getLocation());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public EmployerProfile getProfileByUserId(int userId) {
        String sql = "SELECT * FROM employer_profile WHERE user_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                EmployerProfile p = new EmployerProfile();
                p.setUserId(rs.getInt("user_id"));
                p.setCompanyName(rs.getString("company_name"));
                p.setIndustry(rs.getString("industry"));
                p.setCompanySize(rs.getInt("company_size"));
                p.setDescription(rs.getString("description"));
                p.setWebsite(rs.getString("website"));
                p.setLocation(rs.getString("location"));
                return p;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}