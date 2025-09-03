package com.kan.kanCake.vo;

import java.sql.Date;

public class OrderList {
	private int order_slno;
	private String order_id;
	private String user_name;
	private int f_userid;
	private int total_items;
	private int order_total;
	private Date order_date;
	private String f_order_status;
	public int getOrder_slno() {
		return order_slno;
	}
	public void setOrder_slno(int order_slno) {
		this.order_slno = order_slno;
	}
	public String getOrder_id() {
		return order_id;
	}
	public void setOrder_id(String order_id) {
		this.order_id = order_id;
	}
	public String getUser_name() {
		return user_name;
	}
	public void setUser_name(String user_name) {
		this.user_name = user_name;
	}
	public int getF_userid() {
		return f_userid;
	}
	public void setF_userid(int f_userid) {
		this.f_userid = f_userid;
	}
	public int getTotal_items() {
		return total_items;
	}
	public void setTotal_items(int total_items) {
		this.total_items = total_items;
	}
	public int getOrder_total() {
		return order_total;
	}
	public void setOrder_total(int order_total) {
		this.order_total = order_total;
	}
	public Date getOrder_date() {
		return order_date;
	}
	public void setOrder_date(Date order_date) {
		this.order_date = order_date;
	}
	public String getF_order_status() {
		return f_order_status;
	}
	public void setF_order_status(String f_order_status) {
		this.f_order_status = f_order_status;
	}
	
	
}
