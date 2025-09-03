package com.kan.kanCake.vo;

import java.time.LocalDateTime;

public class Cart_table {
private int cart_id;
private int f_user_id;
private int f_cake_id;
private int cart_qty;
private LocalDateTime updated_at;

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
public int getCart_qty() {
	return cart_qty;
}
public void setCart_qty(int cart_qty) {
	this.cart_qty = cart_qty;
}
public LocalDateTime getUpdated_at() {
	return updated_at;
}
public void setUpdated_at(LocalDateTime updated_at) {
	this.updated_at = updated_at;
}

}
