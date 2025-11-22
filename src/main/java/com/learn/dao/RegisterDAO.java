package com.learn.dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.learn.bean.RegisterUserBean;

public class RegisterDAO {

    public String saveUser(RegisterUserBean user) {
    	try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	
        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/bank", "root", "root@1987")) {
            String query = "INSERT INTO account(username,password,email) VALUES (?,?,?)";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            if(ps.executeUpdate() > 0) {
            	return null;
            }
            	
//            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return "Error in saving details in DB";
        }
		return null;
    }

    public RegisterUserBean getUserByEmail(String email) {
    	try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/bank", "root", "root@1987")) {
            String query = "SELECT * FROM account WHERE email=?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new RegisterUserBean(
                    rs.getString("username"),
                    rs.getString("email"),
                    rs.getString("password")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
