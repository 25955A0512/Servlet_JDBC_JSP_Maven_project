package lax.pari.web;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import lax.pari.web.dao.DataDAO;
import lax.pari.web.model.Data;

/**
 * Servlet implementation class GetDataController
 */
//@WebServlet("/getdata")
public class GetDataController extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	  int id = Integer.parseInt(request.getParameter("id"));
	  
	  DataDAO dao = new DataDAO();
	  Data a1 = dao.getdata(id);	
	  
	  request.setAttribute("data", a1);
	  
	  RequestDispatcher rd = request.getRequestDispatcher("Datashow.jsp");
	  rd.forward(request, response);
	}
	
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    int id = Integer.parseInt(request.getParameter("id"));
	    String name = request.getParameter("name");
	    String tech = request.getParameter("tech");

	    DataDAO dao = new DataDAO();

	    boolean status = dao.postdata(id, name, tech);

	    if (status) {
	        response.getWriter().println("Data inserted successfully");
	    } else {
	        response.getWriter().println("Error inserting data");
	    }
	}
	
	



}
