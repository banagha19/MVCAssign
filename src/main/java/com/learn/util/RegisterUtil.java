package com.learn.util;
import jakarta.servlet.http.HttpServletRequest;

public class RegisterUtil {
	
	public static String validateRequest(HttpServletRequest request) {
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		String email = request.getParameter("email");
		
		if(username.isBlank() || password.isBlank() || email.isBlank()) {
			return "Registration fields should not be blank";
		}
		
		return null;
	}
}
