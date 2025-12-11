package com.voting.pages;

import java.io.IOException;
import java.io.PrintWriter;

import com.voting.dao.CandidateDao;
import com.voting.dao.CandidateDaoImpl;

import jakarta.servlet.Servlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet implementation class CandidateUpdate
 */
@WebServlet("/candidateupdate")
public class CandidateUpdate extends HttpServlet {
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
	    response.setContentType("text/html");

	    try {
	        int candidateId = Integer.parseInt(request.getParameter("id"));

	     
	        response.sendRedirect("Update.jsp?cid=" + candidateId);

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    response.setContentType("text/html");

	    try (PrintWriter pw = response.getWriter()) {

	        String name = request.getParameter("name");
	        String party = request.getParameter("party");

	        // Read id from JSP (cid)
	        String cidStr = request.getParameter("cid");

	        if (cidStr == null || cidStr.equals("null") || cidStr.isEmpty()) {
	            throw new RuntimeException("cid missing — form is not sending cid");
	        }

	        int candidateId = Integer.parseInt(cidStr);

	        try {
	            String update = candidateDao.update(name, party, candidateId);

	            if (update.contains("Successfully")) {
	                response.sendRedirect("candidate?update=" + update);
	            } else {
	                response.sendRedirect("candidate?update=Failed");
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}


}
