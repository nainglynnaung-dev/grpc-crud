package com.nla.ly.modal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Product {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long syskey;
	private String productName;
	private double price;
	private String category;
	public Long getSyskey() {
		return syskey;
	}
	public void setSyskey(Long syskey) {
		this.syskey = syskey;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public String getCategoryName() {
		return category;
	}
	public void setCategoryName(String categoryName) {
		category = categoryName;
	}
	
	

}
