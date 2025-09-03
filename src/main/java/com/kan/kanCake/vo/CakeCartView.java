package com.kan.kanCake.vo;

public class CakeCartView {
	  private int cart_id;
	  private int f_user_id;
	 private int cake_id;
	    private String cake_image;
	    private String cake_name;
	    private Integer cake_price;
	    private int cart_qty;
	  
	    public int getCart_id() {
			return cart_id;
		}
		public void setCart_id(int cart_id) {
			this.cart_id = cart_id;
		}
		public int getCake_id() {
			return cake_id;
		}
		public void setCake_id(int cake_id) {
			this.cake_id = cake_id;
		}
		public String getCake_image() {
			return cake_image;
		}
		public void setCake_image(String cake_image) {
			this.cake_image = cake_image;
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
		
		
		public void setCake_price(Integer cake_price) {
			this.cake_price = cake_price;
		}
		public int getF_user_id() {
			return f_user_id;
		}
		public void setF_user_id(int f_user_id) {
			this.f_user_id = f_user_id;
		}
		
}
