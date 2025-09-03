package com.kan.kanCake.vo;

public class OrderRequest {
private int	order_id;
private int	f_user_id;
private int f_cart_qty;
private	int order_total;
private String order_date;
private String status;
public int getOrder_id() {
	return order_id;
}
public void setOrder_id(int order_id) {
	this.order_id = order_id;
}
public int getF_user_id() {
	return f_user_id;
}
public void setF_user_id(int f_user_id) {
	this.f_user_id = f_user_id;
}
public int getF_cart_qty() {
	return f_cart_qty;
}
public void setF_cart_qty(int f_cart_qty) {
	this.f_cart_qty = f_cart_qty;
}
public int getOrder_total() {
	return order_total;
}
public void setOrder_total(int order_total) {
	this.order_total = order_total;
}
public String getOrder_date() {
	return order_date;
}
public void setOrder_date(String order_date) {
	this.order_date = order_date;
}
public String getStatus() {
	return status;
}
public void setStatus(String status) {
	this.status = status;
}

}
