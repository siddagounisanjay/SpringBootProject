package com.Project.SpringBootProject.Dto;

public class ProductDto {
private String name;
private int quantity;
private String category;
private int priceperunit;
private String brandname;
private String description;
public ProductDto(String name, int quantity, String category, int priceperunit, String brandname, String description) {
	super();
	this.name = name;
	this.quantity = quantity;
	this.category = category;
	this.priceperunit = priceperunit;
	this.brandname = brandname;
	this.description = description;
}
public ProductDto() {
	super();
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
public int getPriceperunit() {
	return priceperunit;
}
public void setPriceperunit(int priceperunit) {
	this.priceperunit = priceperunit;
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


}
