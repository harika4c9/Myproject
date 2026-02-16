package com.example.RevHireproject.dao.implementation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.example.RevHireproject.config.DBConnection;
import com.example.RevHireproject.dao.UserDAO;
import com.example.RevHireproject.models.User;

public class UserDAOimpl implements UserDAO {

	@Override
	public boolean registerUser(User user) {
		String sql = "INSERT INTO users (email, password, role, security_question, security_answer) VALUES (?,?,?,?,?)";
//		? are placeholders, not usually directly filled with strings. To give state the preparedstatement is used
//		establishing database connection
		try (Connection conn = DBConnection.getConnection(); 
//		pre-compiled sql statement that prevents SQL injection by treating user input as data.
				
//				binding data to placeholders
				PreparedStatement stmt = conn.prepareStatement(sql)){
			stmt.setString(1,  user.getEmail());
			stmt.setString(2,  user.getPassword());
			stmt.setString(3,  user.getRole());
			stmt.setString(4,  user.getSecurityQuestion());
			stmt.setString(5,  user.getSecurityAnswer());
			
//			executeUpdate is used for insert, update, and delete, return a number of rows changed.
			int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
		}
		catch (Exception e)
		{
			e.printStackTrace();
			return false;
		}
		
	}
    @Override
    public User loginUser(String email, String password) {

        String sql = "SELECT * FROM users WHERE email = ? AND password = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);
            pstmt.setString(2, password);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    User user = new User();
                    user.setUserId(rs.getInt("user_id"));
                    user.setEmail(rs.getString("email"));
                    user.setRole(rs.getString("role"));
                    user.setProfileCompletionPercent(
                            rs.getInt("profile_completion_percent"));
                    return user;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public String getSecurityQuestion(String email) {

        String sql = "SELECT security_question FROM users WHERE email = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("security_question");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean validateSecurityAnswer(String email, String answer) {

        String sql = "SELECT 1 FROM users WHERE email = ? AND UPPER(security_answer) = UPPER(?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);
            pstmt.setString(2, answer);

            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
 // Inside com.example.RevHireproject.dao.implementation.UserDAOimpl
    @Override
    public boolean emailExists(String email) {
        String sql = "SELECT COUNT(*) FROM users WHERE email = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) { 
            e.printStackTrace(); 
        }
        return false;
    }
    @Override
    public boolean updatePassword(String email, String newPassword) {

        String sql = "UPDATE users SET password = ? WHERE email = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, newPassword);
            pstmt.setString(2, email);
            return pstmt.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

}
