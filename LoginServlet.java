package com.yash.controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.yash.dao.AdminDao;
import com.yash.dao.AdminDaoImpl;
//import com.yash.dao.InternDao;
//import com.yash.dao.InternDaoImpl;
import com.yash.dao.InternDao;
import com.yash.dao.InternDaoImpl;

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    private static AdminDao adminDao = new AdminDaoImpl();  
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		InternDao internDao = new InternDaoImpl();
		String username = request.getParameter("username");
        String password = request.getParameter("password");

        try {
			if (adminDao.isValidUser(username, password)) {
			    HttpSession session = request.getSession();
			    session.setAttribute("username", username);
			    session.setAttribute("internDetails", internDao.getDetails());
			    response.sendRedirect("InternDetail.jsp");
			    //System.out.println("Hi - "+username);
//        if (username.equals("Abby")) {
//        	response.sendRedirect("Register.jsp");
//       
			    } 
			    else {
			    response.sendRedirect("Admin.jsp?error=1");
				System.out.println("Wrong input");
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}


}