package com.yash.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.yash.dao.InternDao;
import com.yash.dao.InternDaoImpl;
import com.yash.model.Intern;


@WebServlet("/DashboardServlet")
public class DashboardServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private InternDao interndao = new InternDaoImpl();
       
    
    public DashboardServlet() {
        super();
    }


    
    protected void interns(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {
		
		List<Intern> interns = interndao.getDetails();
		request.getSession().setAttribute("internDetails", interns);
		RequestDispatcher dispatcher = request.getRequestDispatcher("InternDetail.jsp");
		dispatcher.forward(request, response);
			
	}
    
    private void deleteIntern(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, ServletException, IOException{
		String name = request.getParameter("name");
		interndao.deleteIntern(name);
		RequestDispatcher dispatcher = request.getRequestDispatcher("InternDetail.jsp");
		dispatcher.forward(request, response);
		
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {		
            interns(request, response);
		
		try {
			
			deleteIntern(request, response);
		} 
		catch (SQLException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
//	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
//			throws ServletException, IOException {
//		interns(request, response);
//		
//		try {
//			
//			deleteIntern(request, response);
//		} catch (SQLException e) {
//			e.printStackTrace();
//		} catch (IOException e) {
//			e.printStackTrace();
//		}
//				
//	}

	
}
