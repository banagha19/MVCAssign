package com.learn.bean;

public class RegisterUserBean {
	private String username;
    private String password;
    private String email;

    public RegisterUserBean() {
    	
    }
    
    public RegisterUserBean(String username,String password,String email) {
        this.username = username;
        this.password = password;
        this.email = email;
    }

	public String getName() {
		return username;
	}

	public void setName(String name) {
		this.username = name;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
    
    
}
