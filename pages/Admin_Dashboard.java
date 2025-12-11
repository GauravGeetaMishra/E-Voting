package com.voting.pages;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.voting.dao.AdminDao;
import com.voting.dao.AdminDaoImpl;
import com.voting.dto.UserDto;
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
 * Servlet implementation class Admin_Dashboard
 */
@WebServlet("/admin_dashboard")
public class Admin_Dashboard extends HttpServlet {
	private static final long serialVersionUID = 1L;
	AdminDao adminDao;

	/**
	 * @see Servlet#init(ServletConfig)
	 */
	public void init(ServletConfig config) throws ServletException {
		// TODO Auto-generated method stub
		System.out.println("Under the init of"+ getClass());
		try {
			adminDao = new AdminDaoImpl();
		}
		catch(Exception e) {
			throw new ServletException("Error in init "+getClass(), e);
		}
	}

	/**
	 * @see Servlet#destroy()
	 */
	public void destroy() {
		// TODO Auto-generated method stub
		try {
			adminDao.cleanUp();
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
		response.setContentType("text/html");
		try(PrintWriter pw = response.getWriter()){
			HttpSession session = request.getSession();
			System.out.println("From LoginServletSession is new "+session.isNew());//t
			System.out.println("Session ID "+session.getId());
			User user = (User) session.getAttribute("user_details");
			String message = request.getParameter("message");
			
			pw.print("<h1 align = 'center'> Hello , " + user.getFirstName() + " " + user.getLastName() + "</h1>");
			if(message!=null) {
				pw.print("<h1 align = 'center'> Hello , " + message + "</h1>");
			}
			List<UserDto> topCandidate= adminDao.fetTopTwocandidates();
			pw.print("<h1 align = 'center'>Top Two Performers Of Election</h1>");
			for(UserDto candidate:topCandidate) {
				
				pw.print("<h3 align = 'center'>" + candidate.getCandidateId()+" | "+candidate.getcandidateName()+" | "+candidate.getParty()+" | "+candidate.getTotalVote()+ "</h3>");
				
			}
			pw.print("<h4 align = 'center'><a href='candidate'>All CandiDate</a></h4>");
			pw.print("<div style='text-align:center;'><button onclick=\"window.location='logoutservlet'\">Log Out</button></div>");

			
			
			
		}
		 catch(Exception e) {
		        e.printStackTrace();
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
