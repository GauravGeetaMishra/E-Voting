package com.voting.pages;

import jakarta.servlet.Servlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.voting.dao.VotingDao;
import com.voting.dao.VotingDaoImpl;
import com.voting.dto.UserDto;
import com.voting.entities.User;

/**
 * Servlet implementation class Voting
 */
@WebServlet("/vote")
public class VotingServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	VotingDao votingDao;

	/**
	 * @see Servlet#init(ServletConfig)
	 */ public void init(ServletConfig config) throws ServletException {
			System.out.println("Under the init of"+ getClass());
			try {
				votingDao = new VotingDaoImpl();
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
				votingDao.cleanUp();
			}
			catch(Exception e) {
				System.out.println("err in destroy - " + getClass() + " " + e);
			}
		}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		User user = (User)session.getAttribute("user_details");
		try {
		String message = votingDao.votedOrNot(user.getId());
		if (message != null && message.contains("Already")) {
		    response.sendRedirect("logoutservlet?message=" + message);
		} else {
		    response.sendRedirect("voting.html");
		}
		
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
		int candidateIdStr = Integer.parseInt(request.getParameter("candidateId"));
		HttpSession session = request.getSession();
		User user = (User)session.getAttribute("user_details");
		try {
		if(user.getRole().equals("voter")) {
		UserDto voterdetail = votingDao.voterdetail(user.getId());
		
		String message = votingDao.vote(voterdetail.getVoterId(), candidateIdStr);
		if(message.contains("Something")){
			response.sendRedirect("voting.html?message="+message);
		}
		else {
			response.sendRedirect("logoutservlet?message=" + message);
		}
		}
		else {
			String message="You can Not Vote,You are not a Voter";
			response.sendRedirect("admin_dashboard?message="+message);
		}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
	  
		    
		   
	
		
		
	}

}
