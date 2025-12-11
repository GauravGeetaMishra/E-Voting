package com.voting.pages;

import java.io.IOException;
import java.io.PrintWriter;

import com.voting.entities.User;

import jakarta.servlet.Servlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet implementation class LogoutServlet
 */
@WebServlet("/logoutservlet")
public class LogoutServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see Servlet#init(ServletConfig)
	 */
	public void init(ServletConfig config) throws ServletException {
		// TODO Auto-generated method stub
	}

	/**
	 * @see Servlet#destroy()
	 */
	public void destroy() {
		// TODO Auto-generated method stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		// TODO Auto-generated method stub
		try(PrintWriter pw = response.getWriter()){
		HttpSession session = request.getSession();
		User user = (User) session.getAttribute("user_details");
		if(user.getRole().equals("voter")) {
		String mesg = request.getParameter("message");
		if(mesg!=null) {
		pw.print("<h1 align='center'>Hello, " + user.getFirstName() + " " + user.getLastName() + "</h1>");
		pw.print("<br>");
		pw.print("<h1 align='center'>Thank You, " + mesg + "</h1>");
		pw.print("<button onclick=\"window.location='logoutservlet'\">Log Out</button>");
		}
		else {
			session.invalidate();
			response.sendRedirect(request.getContextPath());
		}
		
		}
        else {
        	session.invalidate();
        	response.sendRedirect(request.getContextPath());
			
		}
		}
		
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
