package com.learn.service;

import com.learn.bean.RegisterUserBean;
import com.learn.dao.RegisterDAO;

public class RegisterService {

	RegisterDAO registerdao=new RegisterDAO();
	public String registerUser(String name, String password,String email) {

        // Check if email already exists
        if (registerdao.getUserByEmail(email) != null) {
            return "This email ID has already been registered";
        }

        // Create bean
        RegisterUserBean user = new RegisterUserBean(name, email, password);

        // Save to DB
        return registerdao.saveUser(user);
    }

	

}
