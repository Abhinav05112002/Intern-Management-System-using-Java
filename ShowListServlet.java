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


/**
 * Servlet implementation class ShowListServlet
 */
@WebServlet("/ShowListServlet")
public class ShowListServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    private InternDao interndao = new InternDaoImpl();  
  
    public ShowListServlet() {
        super();
       
    }

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		try {
			 
	           showList(request, response);
	           
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ServletException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	private void showList(HttpServletRequest request, HttpServletResponse response) throws SQLException, ServletException, IOException {

		String name = request.getParameter("update");
		request.getSession().setAttribute("internList",interndao.getInternDetailsByName(name).get(0));
    	RequestDispatcher dispatcher = request.getRequestDispatcher("EditDetail.jsp");
    	System.out.println(interndao.getInternDetailsByName(name).toString());
    	
		dispatcher.forward(request, response);

	}

}
