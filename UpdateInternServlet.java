package com.yash.controller;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.yash.dao.InternDao;
import com.yash.dao.InternDaoImpl;
import com.yash.model.Intern;

/**
 * Servlet implementation class UpdateInternServlet
 */
//@WebServlet("/updateServlet")
public class UpdateInternServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private InternDao interndao = new InternDaoImpl();
	
	@Override
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		
		String Email =request.getParameter("Email ID");
    	String Name =request.getParameter("Name");
    	long Phoneno =Long.parseLong(request.getParameter("phoneNo"));
    	String UGPGcourse= request.getParameter("UG/PG");    
    	String Currentsem= request.getParameter("Current Semester");
    	int Yearofpassing=Integer.parseInt(request.getParameter("Year Of Passing"));
    	String Coursename= request.getParameter("Course Name");
    	String Branch= request.getParameter("Branch Name");
    	String College=request.getParameter("College");
    	String Collegelocation = request.getParameter("Location Of College");
    	String Interntech =request.getParameter("Internship Technology");
    	String Knowntech =request.getParameter("knowntech");
    	String Referral =request.getParameter("Referral");	    	
    	String Nameofperson =request.getParameter("Name Of Person");	    	
    	int Duration=Integer.parseInt(request.getParameter("Duration Of Internship"));
    	Date Startingdate= Date.valueOf(request.getParameter("Start Date"));

		Intern intern=new Intern(Email,Name,Phoneno,UGPGcourse,Currentsem,Yearofpassing,Coursename,Branch,College,Collegelocation,Interntech,Knowntech,Referral,Nameofperson,Duration,Startingdate);
		
		try {
			//request.setAttribute("internList",interndao.getInternDetailsByName(Name));
			interndao.updateIntern(intern);
		} 
		catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		request.getSession().setAttribute("internDetails",interndao.getDetails());
		response.sendRedirect("InternDetail.jsp");   		
	}


}
