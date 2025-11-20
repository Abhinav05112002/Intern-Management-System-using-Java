package com.yash.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DBUtil {
	 private static final String URL = "jdbc:mysql://localhost:3306/internmanagement";
	 private static final String USERNAME = "root";
	 private static final String PASSWORD = "root";
    static {
        try {
            // Load the MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
        } 
        catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
    	System.out.println("Connection Build");
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

	public static PreparedStatement createPreparedStatement(Connection conn, String sql) throws SQLException {
		// TODO Auto-generated method stub
		System.out.println("PreparedStatement");
		return conn.prepareStatement(sql);
	}

	public static ResultSet getResultSet(PreparedStatement stmt) throws SQLException {
		// TODO Auto-generated method stub
		System.out.println("Result Set");
		return stmt.executeQuery();
	}

	public static void closeConnection(Connection conn) {
		// TODO Auto-generated method stub
		
	}

	public static void closePreparedStatement(PreparedStatement stmt) {
		// TODO Auto-generated method stub
		
	}

	public static void closeResultSet(ResultSet rs) {
		// TODO Auto-generated method stub
		
	}


}