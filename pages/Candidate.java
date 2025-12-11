package com.voting.pages;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.voting.dao.AdminDaoImpl;
import com.voting.dao.CandidateDao;
import com.voting.dao.CandidateDaoImpl;
import com.voting.dto.UserDto;
import com.voting.entities.User;

/**
 * Servlet implementation class Candidate
 */
@WebServlet("/candidate")
public class Candidate extends HttpServlet {
	private static final long serialVersionUID = 1L;
	CandidateDao candidateDao;

	/**
	 * @see Servlet#init(ServletConfig)
	 */
	public void init(ServletConfig config) throws ServletException {
		// TODO Auto-generated method stub
		System.out.println("Under the init of"+ getClass());
		try {
			candidateDao = new CandidateDaoImpl();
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
			candidateDao.cleanUp();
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
			
			
			pw.print("<h1 align = 'center'> Hello , " + user.getFirstName() + " " + user.getLastName() + "</h1>");
			String idStr = request.getParameter("id");
			if(idStr != null && !idStr.isEmpty()) {
			    int delid = Integer.parseInt(idStr);
			    String message = candidateDao.delete(delid);
			    if(message.contains("Deleted")) {
			    	pw.print("<h3>The Candidate Deleted Successfully</h3>");
			    }
			    else {
			    	System.out.println(message);
			    }
			}
			List<UserDto> allCandidate= candidateDao.fetAllCandidates();
			String update = request.getParameter("update");
			if(update!=null) {
			pw.print("<h4 align = 'center'>"+update+"</h4>");}
			for(UserDto candidate:allCandidate) {
				
				String Dellink="<a href='candidate?id="+candidate.getCandidateId()+"'>Delete</a>";
				String Updlink="<a href='candidateupdate?id="+candidate.getCandidateId()+"'>Update</a>";
				pw.print("<h3 align = 'center'>" + candidate.getCandidateId()+" | "+candidate.getcandidateName()+" | "+candidate.getParty()+" | "+candidate.getTotalVote()+ " | "+ Dellink+" | "+ Updlink+ "</h3>");
				
			}
			pw.print("<h4 align = 'center'><a href='admin_dashboard'>Back</a></h4>");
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
