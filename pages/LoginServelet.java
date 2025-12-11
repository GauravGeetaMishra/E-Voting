package com.voting.pages;

import java.io.IOException;
import java.io.PrintWriter;

import com.voting.dao.UserDao;
import com.voting.dao.UserDaoImpl;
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
 * Servlet implementation class LoginServelet
 */
@WebServlet(urlPatterns="/authenticate", loadOnStartup=1)
public class LoginServelet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private UserDao userDao;

	/**
	 * @see Servlet#init(ServletConfig)
	 */
	public void init(ServletConfig config) throws ServletException {
		System.out.println("Under the init of"+ getClass());
		try {
			userDao = new UserDaoImpl();
		}
		catch(Exception e) {
			throw new ServletException("Error in init "+getClass(), e);
		}
		// TODO Auto-generated method stub
	}

	/**
	 * @see Servlet#destroy()
	 */
	public void destroy() {
		// TODO Auto-generated method stub
		try {
			userDao.cleanUp();
		}
		catch(Exception e) {
			System.out.println("err in destroy - " + getClass() + " " + e);
		}
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.setContentType("text/html");
		try(PrintWriter pw = response.getWriter()){
			String email = request.getParameter("em");
			String password = request.getParameter("pass");
			try {
			User user = userDao.authenticate(email, password);
			if(user!=null) {
				HttpSession session = request.getSession();
				System.out.println("From LoginServletSession is new "+session.isNew());//t
				System.out.println("Session ID "+session.getId());
				session.setAttribute("user_details", user);
				if (user.getRole().equals("voter"))
					response.sendRedirect("voter_dashboard");
				else
					response.sendRedirect("admin_dashboard");
				
			}
			else {
				pw.print("<h2 align=center>Login Failed PleaseInvalid Credentioal  --"+"<a href='login.html'>Retry</a>"+"</h2>");
			}
			}
			catch(Exception e) {
				throw new ServletException("err in do-post " + getClass(), e);
				
			}
			
			
		}
	}

}
