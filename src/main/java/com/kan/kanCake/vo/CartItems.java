package com.kan.kanCake.vo;

public class CartItems {
private int cart_id;
private int f_user_id;
private int f_cake_id;
private String cake_name;
private int cake_price;
private int cart_qty;
public int getCart_id() {
	return cart_id;
}
public void setCart_id(int cart_id) {
	this.cart_id = cart_id;
}
public int getF_user_id() {
	return f_user_id;
}
public void setF_user_id(int f_user_id) {
	this.f_user_id = f_user_id;
}
public int getF_cake_id() {
	return f_cake_id;
}
public void setF_cake_id(int f_cake_id) {
	this.f_cake_id = f_cake_id;
}
public String getCake_name() {
	return cake_name;
}
public void setCake_name(String cake_name) {
	this.cake_name = cake_name;
}
public int getCake_price() {
	return cake_price;
}
public void setCake_price(int cake_price) {
	this.cake_price = cake_price;
}
public int getCart_qty() {
	return cart_qty;
}
public void setCart_qty(int cart_qty) {
	this.cart_qty = cart_qty;
}

}
