package com.yash.controller;

import java.io.IOException;
import java.sql.Date;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.yash.dao.InternDao;
import com.yash.dao.InternDaoImpl;
import com.yash.model.Intern;

/**
 * Servlet implementation class RegisterServlet
 */
@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static InternDao internDao = new InternDaoImpl();

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public RegisterServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		String email = request.getParameter("Email ID");
		String name = request.getParameter("Name");
		Long phoneNo = Long.parseLong(request.getParameter("Mobile No"));
		String UGPGcourse = request.getParameter("UG/PG");
		String currentsem = request.getParameter("Current Semester");
		String yearofpassing = request.getParameter("Year Of Passing");
		String coursename = request.getParameter("Course Name");
		String branch = request.getParameter("Branch Name");
		String college = request.getParameter("College");
		String collegelocation = request.getParameter("Location Of College");
		String techinternship = request.getParameter("Internship Technology");
		//Multiple technologies 
		ArrayList<String> tech = new ArrayList<String>();
		tech.add(request.getParameter("React"));
		tech.add(request.getParameter("C++"));
		tech.add(request.getParameter("Java"));
		tech.add(request.getParameter("MySQL"));
		tech.add(request.getParameter("Other"));
		tech.removeIf(element -> element == null);
		String knowntech = tech.toString();
		String referral = request.getParameter("Referral");
		String nameofperson = request.getParameter("Name Of Person");
		int duration = Integer.parseInt(request.getParameter("Duration Of Internship"));
		String startingdate = request.getParameter("Start Date");
		
		
		Intern intern = new Intern();
		intern.setEmail(email);
		intern.setName(name);
		intern.setPhoneNo(phoneNo);
		intern.setUGPGcourse(UGPGcourse);
		intern.setCurrentsem(currentsem);
		intern.setYearofpassing(Integer.parseInt(yearofpassing));
		intern.setCoursename(coursename);
		intern.setBranch(branch);
		intern.setCollege(college);
		intern.setCollegelocation(collegelocation);
		intern.setTechinternship(techinternship);
		intern.setKnowntech(knowntech);
		intern.setReferral(referral);
		intern.setNameofperson(nameofperson);
		intern.setDuration(duration);
		intern.setStartingdate(Date.valueOf(startingdate));

		// UserDao userDao = new UserDaoImpl();
		if (internDao.insertIntern(intern)) {
			response.sendRedirect("Register.jsp?registration=success");
		} 
		else {
			response.sendRedirect("Register.jsp?error=1");
		}
	}

}