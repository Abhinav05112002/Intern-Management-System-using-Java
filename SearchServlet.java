package com.yash.controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.yash.dao.InternDao;
import com.yash.dao.InternDaoImpl;

@WebServlet("/SearchServlet")
public class SearchServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private InternDao interndao = new InternDaoImpl();
    public SearchServlet() {
        super();
        
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			searchIntern(request, response);
		} 
		catch (SQLException | IOException | ServletException e) {
			e.printStackTrace();
		}	
	}
	
	
    private void searchIntern(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		String name = request.getParameter("name");
		if(!name.isBlank() || !name.isEmpty())
		{
		request.setAttribute("internDetails", interndao.getInternDetailsByName(name));
		RequestDispatcher dispatcher = request.getRequestDispatcher("InternDetail.jsp");
		dispatcher.forward(request, response);
		}
		
		else
		{
			request.setAttribute("internDetails", interndao.getDetails());
			RequestDispatcher dispatcher = request.getRequestDispatcher("InternDetail.jsp");
			dispatcher.forward(request, response);
		}
	
		}
    
}