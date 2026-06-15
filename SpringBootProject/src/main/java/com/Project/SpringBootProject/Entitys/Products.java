package com.Project.SpringBootProject.Entitys;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Products {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getBrandname() {
		return brandname;
	}
	public void setBrandname(String brandname) {
		this.brandname = brandname;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getAvaliabiltystatus() {
		return avaliabiltystatus;
	}
	public void setAvaliabiltystatus(String avaliabiltystatus) {
		this.avaliabiltystatus = avaliabiltystatus;
	}
	public Products() {
		super();
	}
	public Products( String name, int quantity, String category, String brandname, String description,
			String avaliabiltystatus) {
		super();
		
		this.name = name;
		this.quantity = quantity;
		this.category = category;
		this.brandname = brandname;
		this.description = description;
		this.avaliabiltystatus = avaliabiltystatus;
		
	}
	private String name;
	private int quantity;
	private String category;
	private String brandname;
	private String description;
	private String avaliabiltystatus;
	


	

}
