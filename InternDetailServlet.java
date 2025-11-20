package com.yash.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.yash.dao.AdminDao;
import com.yash.dao.AdminDaoImpl;
import com.yash.dao.InternDao;
import com.yash.dao.InternDaoImpl;
import com.yash.model.Admin;

/**
 * Servlet implementation class InternDetailServlet
 */
@WebServlet("/InternDetailServlet")
public class InternDetailServlet extends HttpServlet {
	private AdminDao admindao = new AdminDaoImpl();
	private InternDao interndao = new InternDaoImpl();
	private static final long serialVersionUID = 1L;
       
    public InternDetailServlet() {
        super();
        
    }

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		Admin admin = (Admin)admindao.getisValidUser(request.getParameter("username"));
		if(admin!=null && admin.getPassword().equals(request.getParameter("password"))) {
			request.setAttribute("internDetails", interndao.getDetails());
			RequestDispatcher dispatcher = request.getRequestDispatcher("InternDetail.jsp");
			dispatcher.forward(request, response);
		}
		else {
			response.sendRedirect("Invaild Details");
		}
				
	}
	
//	String password = request.getParameter("password");{
//	
//	if(password == null || password.isEmpty()) {
//		response.sendRedirect("Invaild Details");
//		return;
//	}

}

