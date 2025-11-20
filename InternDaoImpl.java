package com.yash.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.yash.model.Intern;
//import com.yash.model.Admin;
import com.yash.util.DBUtil;

public class InternDaoImpl implements InternDao {
	private Connection conn = null;
	private PreparedStatement stmt = null;
	private ResultSet rs = null;

	@Override
	public boolean insertIntern(Intern intern) {
		String query = "INSERT INTO intern (email,name,phoneno,UGPGcourse,currentsem,yearofpassing,coursename,branch,college,collegelocation,technologyforinternship,knowntechnologies,referral,nameofperson,duration,startingdate) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	 	 try (Connection connection = DBUtil.getConnection();
	            PreparedStatement preparedStatement = connection.prepareStatement(query)) {

	            preparedStatement.setString(1, intern.getEmail());
	            preparedStatement.setString(2, intern.getName());
	            preparedStatement.setLong(3, intern.getPhoneNo());
	            preparedStatement.setString(4, intern.getUGPGcourse());
	            preparedStatement.setString(5, intern.getCurrentsem());
	            preparedStatement.setInt(6, intern.getYearofpassing());
	            preparedStatement.setString(7, intern.getCoursename());
	            preparedStatement.setString(8, intern.getBranch());
	            preparedStatement.setString(9, intern.getCollege());
	            preparedStatement.setString(10, intern.getCollegelocation());
	            preparedStatement.setString(11, intern.getTechinternship());
	            preparedStatement.setString(12, intern.getKnowntech());
	            preparedStatement.setString(13, intern.getReferral());
	            preparedStatement.setString(14, intern.getNameofperson());
	            preparedStatement.setInt(15, intern.getDuration());
	            preparedStatement.setDate(16, intern.getStartingdate());
	            
	            
	            int rows = preparedStatement.executeUpdate();
	            System.out.println("Query Runned");
	            return rows > 0;
	        } 
	 	 
	 	 catch (SQLException e) {
	            e.printStackTrace();
	            return false;
	        }	
	
	}
	
	public List<Intern> getDetails() {
		List<Intern> interns = new ArrayList<>();
		try {
			conn = DBUtil.getConnection();
			String sql = "select * from intern";
			stmt = DBUtil.createPreparedStatement(conn, sql);
			ResultSet rs = DBUtil.getResultSet(stmt);
			while (rs.next()) {
				 Intern intern = new Intern();				
				        intern.setEmail(rs.getString("email"));		
				        intern.setName(rs.getString("name"));
						intern.setPhoneNo(rs.getLong("phoneNo"));
						intern.setUGPGcourse(rs.getString("UGPGcourse"));
						intern.setCurrentsem(rs.getString("currentsem"));						
						intern.setYearofpassing(rs.getInt("yearofpassing"));
						intern.setCoursename(rs.getString("coursename"));
						intern.setBranch(rs.getString("branch"));
						intern.setCollege(rs.getString("college"));
						intern.setCollegelocation(rs.getString("collegelocation"));
						intern.setTechinternship(rs.getString("technologyforinternship"));
						intern.setKnowntech(rs.getString("knowntechnologies"));
						intern.setReferral(rs.getString("referral"));
						intern.setNameofperson(rs.getString("nameofperson"));
						intern.setDuration(rs.getInt("duration"));
						intern.setStartingdate(rs.getDate("startingdate"));
				
				interns.add(intern);
						
			}
			
		}
		catch (SQLException e) {
			System.out.println(e);
		}
		finally {
			DBUtil.closeConnection(conn);
			DBUtil.closePreparedStatement(stmt);
		    DBUtil.closeResultSet(rs);
		}
				
		return interns;
	}

	
	public boolean deleteIntern(String name) throws SQLException {
		boolean rowDeleted;
		try {
			conn = DBUtil.getConnection();
			String sql = "delete from intern where name = ?";
			stmt = DBUtil.createPreparedStatement(conn, sql);
			stmt.setString(1, name);
			rowDeleted = stmt.executeUpdate() > 0;
		}
		finally {
			DBUtil.closeConnection(conn);
			DBUtil.closePreparedStatement(stmt);
		}
		return rowDeleted;
	}

	public Intern updateIntern(Intern intern) throws SQLException {
		try {
			conn = DBUtil.getConnection();
			String sql = "update intern set email=?, phoneNo=?, UGPGcourse=?, currentsem=?, yearofpassing=?, coursename=?, branch=?, college=?, collegelocation=?, technologyforinternship=?, knowntechnologies=?, referral=?, nameofperson=?, duration=?, startingdate=? where name=?";
			
			//stmt = DBUtil.createPreparedStatement(conn, sql);
			stmt=conn.prepareStatement(sql);
			
			System.out.println(intern);
            stmt.setString(1, intern.getEmail());        
            stmt.setLong(2, intern.getPhoneNo());
            stmt.setString(3, intern.getUGPGcourse());
            stmt.setString(4, intern.getCurrentsem());
            stmt.setInt(5, intern.getYearofpassing());
            stmt.setString(6, intern.getCoursename());
            stmt.setString(7, intern.getBranch());
            stmt.setString(8, intern.getCollege());
            stmt.setString(9, intern.getCollegelocation());
            stmt.setString(10, intern.getTechinternship());
            stmt.setString(11, intern.getKnowntech());
            stmt.setString(12, intern.getReferral());
            stmt.setString(13, intern.getNameofperson());
            stmt.setInt(14, intern.getDuration());
            stmt.setDate(15, intern.getStartingdate());
            stmt.setString(16, intern.getName());
            
            stmt.executeUpdate();
            
            return intern; 
		}
		finally {
			DBUtil.closeConnection(conn);
			DBUtil.closePreparedStatement(stmt);
		}		
}

	
	public List<Intern> getInternDetailsByName(String name) throws SQLException {
		List<Intern> internlist = new ArrayList<>();
		
		try {
			conn = DBUtil.getConnection();
			String sql = "select * from intern where name = ?";
			stmt = DBUtil.createPreparedStatement(conn, sql);
			stmt.setString(1, name);
			ResultSet rs = stmt.executeQuery();
			
			while (rs.next()) {
				Intern intern = new Intern();
				intern.setEmail(rs.getString("email"));
				intern.setName(rs.getString("name"));
				intern.setPhoneNo(rs.getLong("phoneNo"));
				intern.setUGPGcourse(rs.getString("UGPGcourse"));
				intern.setCurrentsem(rs.getString("currentsem"));
				intern.setYearofpassing(rs.getInt("yearofpassing"));
				intern.setCoursename(rs.getString("coursename"));
				intern.setBranch(rs.getString("branch"));
				intern.setCollege(rs.getString("college"));
				intern.setCollegelocation(rs.getString("collegelocation"));
				intern.setTechinternship(rs.getString("technologyforinternship"));
				intern.setKnowntech(rs.getString("knowntechnologies"));
				intern.setReferral(rs.getString("referral"));
				intern.setNameofperson(rs.getString("nameofperson"));
				intern.setDuration(rs.getInt("duration"));
				intern.setStartingdate(rs.getDate("startingdate"));
				
				internlist.add(intern);
				
			}
		}
		
		finally {
			DBUtil.closeConnection(conn);
			DBUtil.closePreparedStatement(stmt);
			DBUtil.closeResultSet(rs);
		}
		
		return internlist;
	}


}