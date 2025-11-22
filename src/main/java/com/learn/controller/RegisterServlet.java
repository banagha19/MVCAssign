package com.learn.controller;

import java.io.IOException;

import com.learn.service.RegisterService;
import com.learn.util.AccountUtil;
import com.learn.util.RegisterUtil;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class RegisterServlet
 */
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public RegisterServlet() {
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see Servlet#init(ServletConfig)
	 */
	public void init(ServletConfig config) throws ServletException {
		// TODO Auto-generated method stub
	}



	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
//		doGet(request, response);
		
		String error = RegisterUtil.validateRequest(request);

		if(error!=null) {
            request.setAttribute("error", error);
            request.getRequestDispatcher("register.jsp").forward(request, response);
		}
		else {
			String username=request.getParameter("username");
			String password = request.getParameter("password");
		    String email = request.getParameter("email");
		        
			RegisterService service=new RegisterService();
			
			error = service.registerUser(username, password, email);

	        if (error==null) {
	            request.setAttribute("msg", "Registration Successful for user: "+username);
	            request.getRequestDispatcher("login.jsp").forward(request, response);
	        } else {
	            request.setAttribute("error", error);
	            request.getRequestDispatcher("register.jsp").forward(request, response);
	        }
		}

	}

}
