package com.kan.kanCake.vo;

import java.time.LocalDate;
import java.util.List;

public class OrderDetailsbyOrderId {

	private String order_id;
	private String user_name;
	private int f_user_id;
	private int total_items;
	private double order_total;
	private LocalDate order_date; // or LocalDate if you prefer
	private String f_order_status;
	private List<ItemDetails> item_details;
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
	public int getF_user_id() {
		return f_user_id;
	}
	public void setF_user_id(int f_user_id) {
		this.f_user_id = f_user_id;
	}
	public int getTotal_items() {
		return total_items;
	}
	public void setTotal_items(int total_items) {
		this.total_items = total_items;
	}
	public double getOrder_total() {
		return order_total;
	}
	public void setOrder_total(double order_total) {
		this.order_total = order_total;
	}
	public LocalDate getOrder_date() {
		return order_date;
	}
	public void setOrder_date(LocalDate order_date) {
		this.order_date = order_date;
	}
	public String getF_order_status() {
		return f_order_status;
	}
	public void setF_order_status(String f_order_status) {
		this.f_order_status = f_order_status;
	}
	public List<ItemDetails> getItem_details() {
		return item_details;
	}
	public void setItem_details(List<ItemDetails> item_details) {
		this.item_details = item_details;
	}
	

}
