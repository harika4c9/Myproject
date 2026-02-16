package com.example.RevHireproject.dao.implementation;

import com.example.RevHireproject.config.DBConnection;
import com.example.RevHireproject.dao.CertificationDAO;
import com.example.RevHireproject.models.Certification;
//import com.example.RevHireproject.utility.DBConnection;
// Assuming this is your utility

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CertificationDAOImpl implements CertificationDAO {

    @Override
    public boolean addCertification(Certification cert) {
        String sql = "INSERT INTO certifications (user_id, cert_name, issuing_organization, issue_date) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, cert.getUserId());
            pstmt.setString(2, cert.getCertName());
            pstmt.setString(3, cert.getIssuingOrganization());
            pstmt.setDate(4, cert.getIssueDate());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Certification> getCertificationsByUserId(int userId) {
        List<Certification> list = new ArrayList<>();
        String sql = "SELECT * FROM certifications WHERE user_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Certification c = new Certification();
                c.setCertId(rs.getInt("cert_id"));
                c.setUserId(rs.getInt("user_id"));
                c.setCertName(rs.getString("cert_name"));
                c.setIssuingOrganization(rs.getString("issuing_organization"));
                c.setIssueDate(rs.getDate("issue_date"));
                list.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean deleteCertification(int certId) {
        String sql = "DELETE FROM certifications WHERE cert_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, certId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}