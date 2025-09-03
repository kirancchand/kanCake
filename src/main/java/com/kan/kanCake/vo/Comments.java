package com.kan.kanCake.vo;

public class Comments {
	private int comments_id;
	private int f_cake_id;
	private String f_cake_name;
	private String comments;
	private int f_user_id;
	private String f_username;
	public int getComments_id() {
		return comments_id;
	}

	public void setComments_id(int comments_id) {
		this.comments_id = comments_id;
	}
	public int getF_cake_id() {
		return f_cake_id;
	}

	public void setF_cake_id(int f_cake_id) {
		this.f_cake_id = f_cake_id;
	}
	
	public String getF_cake_name() {
		return f_cake_name;
	}

	public void setF_cake_name(String f_cake_name) {
		this.f_cake_name = f_cake_name;
	}

	

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	

	public int getF_user_id() {
		return f_user_id;
	}

	public void setF_user_id(int f_user_id) {
		this.f_user_id = f_user_id;
	}

	public String getF_username() {
		return f_username;
	}

	public void setF_username(String f_username) {
		this.f_username = f_username;
	}

}
