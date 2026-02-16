package com.example.RevHireproject.dao.implementation;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;

import com.example.RevHireproject.config.DBConnection;
import com.example.RevHireproject.dao.ResumeDAO;

public class ResumeDAOImpl  implements ResumeDAO{
	
	@Override
    public boolean resumeExists(int userId) {
        String sql = "SELECT resume_id FROM resume WHERE user_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) { return false; }
    }

public int createAndReturnId(int userId) {

    String sql = "INSERT INTO resume (user_id) VALUES (?) RETURNING resume_id INTO ?";

    try (Connection con = DBConnection.getConnection();
         CallableStatement cs = con.prepareCall(sql)) {

        cs.setInt(1, userId);
        cs.registerOutParameter(2, Types.INTEGER);
        cs.execute();

        return cs.getInt(2);

    } catch (Exception e) {
        e.printStackTrace();
    }
    return -1;
}

public int getResumeIdByUser(int userId) {
    String sql = "SELECT resume_id FROM resume WHERE user_id = ?";
    // Initialize with -1 to distinguish from a valid ID
    int id = -1; 
    
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setInt(1, userId);
        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                id = rs.getInt("resume_id");
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return id; 
}

}
