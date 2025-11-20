package com.yash.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.yash.model.Admin;
import com.yash.util.DBUtil;

public class AdminDaoImpl implements AdminDao {

	@Override
	public boolean isValidUser(String username, String password) {
		String query = "SELECT * FROM admin WHERE username = ? AND password = ?";
   	 try (Connection connection = DBUtil.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(query)) {

           preparedStatement.setString(1, username);
           preparedStatement.setString(2, password);

           ResultSet resultSet = preparedStatement.executeQuery();

           return resultSet.next();
       } catch (SQLException e) {
           e.printStackTrace();
           return false;
       }
		
	}

//	@Override
//	public Object getisValidUser(String parameter) {
//		// TODO Auto-generated method stub
//		return null;
//	}

	@Override
	public Admin getisValidUser(String parameter) {
		
		return null;
	}
	
}