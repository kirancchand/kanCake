package com.kan.kanCake.vo;

import java.time.LocalDateTime;
import java.util.Date;

public class Order_table {
	 private int order_slno;
	  private String order_id;
	    private int f_userid;
	    private int total_items;
	    private int order_total;
	    private LocalDateTime  updated_at;
	    private String status;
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
		
		public LocalDateTime getUpdated_at() {
			return updated_at;
		}
		public void setUpdated_at(LocalDateTime updated_at) {
			this.updated_at = updated_at;
		}
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
		
		
	    
}
