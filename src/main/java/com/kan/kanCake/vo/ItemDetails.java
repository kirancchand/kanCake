package com.kan.kanCake.vo;

public class ItemDetails {
	 private String cake_name;
	 private String cake_image;
	 private int cake_id;
	    private double cake_price;
	    private int quantity;
		
		public String getCake_name() {
			return cake_name;
		}
		
		public String getCake_image() {
			return cake_image;
		}

		public void setCake_image(String cake_image) {
			this.cake_image = cake_image;
		}

		public void setCake_name(String cake_name) {
			this.cake_name = cake_name;
		}
		public int getCake_id() {
			return cake_id;
		}
		public void setCake_id(int cake_id) {
			this.cake_id = cake_id;
		}
		public double getCake_price() {
			return cake_price;
		}
		public void setCake_price(double cake_price) {
			this.cake_price = cake_price;
		}
		public int getQuantity() {
			return quantity;
		}
		public void setQuantity(int quantity) {
			this.quantity = quantity;
		}
		
	    
}
