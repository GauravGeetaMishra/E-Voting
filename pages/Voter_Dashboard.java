package com.voting.pages;

import java.io.IOException;
import java.io.PrintWriter;

import com.voting.dao.UserDaoImpl;
import com.voting.dao.VotingDao;
import com.voting.dao.VotingDaoImpl;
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
 * Servlet implementation class Patient_Dashboard
 */
@WebServlet(urlPatterns="/voter_dashboard", loadOnStartup=2)
public class Voter_Dashboard extends HttpServlet {
	private static final long serialVersionUID = 1L;
	VotingDao votingDao;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Voter_Dashboard() {
        super();
        // TODO Auto-generated constructor stub
    }
    
    public void init(ServletConfig config) throws ServletException {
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
		// TODO Auto-generated method stub
		response.setContentType("text/html");
		try(PrintWriter pw = response.getWriter()){
			HttpSession session = request.getSession();
			System.out.println("From LoginServletSession is new "+session.isNew());//t
			System.out.println("Session ID "+session.getId());
			User user = (User) session.getAttribute("user_details");
			pw.print("<h1 align = 'center'> Hello , " + user.getFirstName() + " " + user.getLastName() + "</h1>");
			
			
		   pw.print("<h3 style='text-align:center;'><a href='vote'>Let Us Vote</a></h3>");
			
			
			

			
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
