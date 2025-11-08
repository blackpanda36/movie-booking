package com.filmbook.request;

public class UserRequest {
	private int user_id;
	private String user_name;
	private String user_phno;
	private String email;
	private String password;
	public UserRequest() {
		super();
	}
	public int getUser_id() {
		return user_id;
	}
	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}
	public String getUser_name() {
		return user_name;
	}
	public void setUser_name(String user_name) {
		this.user_name = user_name;
	}
	public String getUser_phno() {
		return user_phno;
	}
	public void setUser_phno(String user_phno) {
		this.user_phno = user_phno;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
}
