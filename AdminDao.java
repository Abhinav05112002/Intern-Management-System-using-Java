package com.yash.dao;

import java.sql.SQLException;

public interface AdminDao {
	
//	boolean addUser(User user);
	boolean isValidUser(String username, String password) throws SQLException;

	Object getisValidUser(String parameter);

}
