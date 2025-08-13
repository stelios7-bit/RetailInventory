package com.entity;

import java.sql.Date;

public class Retail {

	int prod_id;
	String prod_name;
	int prod_quantity;
	Date manf_date;
	Date exp_date;
	public Retail(int prod_id, String prod_name, int prod_quantity, Date manf_date, Date exp_date) {
		super();
		this.prod_id = prod_id;
		this.prod_name = prod_name;
		this.prod_quantity = prod_quantity;
		this.manf_date = manf_date;
		this.exp_date = exp_date;
	}
	public int getProd_id() {
		return prod_id;
	}
	public void setProd_id(int prod_id) {
		this.prod_id = prod_id;
	}
	public String getProd_name() {
		return prod_name;
	}
	public void setProd_name(String prod_name) {
		this.prod_name = prod_name;
	}
	public int getProd_quantity() {
		return prod_quantity;
	}
	public void setProd_quantity(int prod_quantity) {
		this.prod_quantity = prod_quantity;
	}
	public Date getManf_date() {
		return manf_date;
	}
	public void setManf_date(Date manf_date) {
		this.manf_date = manf_date;
	}
	public Date getExp_date() {
		return exp_date;
	}
	public void setExp_date(Date exp_date) {
		this.exp_date = exp_date;
	}
	
	
	
}
