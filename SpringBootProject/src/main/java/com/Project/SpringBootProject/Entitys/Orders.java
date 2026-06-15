package com.Project.SpringBootProject.Entitys;

import java.util.List;

import org.hibernate.annotations.ManyToAny;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
@Entity
public class Orders {
@Id
@GeneratedValue(strategy = GenerationType.AUTO)
private int id;
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public List<Products> getPl() {
	return pl;
}
public void setPl(List<Products> pl) {
	this.pl = pl;
}
public Customer getC() {
	return c;
}
public void setC(Customer c) {
	this.c = c;
}
public Carrier getCc() {
	return cc;
}
public void setCc(Carrier cc) {
	this.cc = cc;
}
public String getOrderstatus() {
	return orderstatus;
}
public void setOrderstatus(String orderstatus) {
	this.orderstatus = orderstatus;
}
public String getDate() {
	return date;
}
public void setDate(String date) {
	this.date = date;
}
public Address getPickup() {
	return pickup;
}
public void setPickup(Address pickup) {
	this.pickup = pickup;
}
public Address getDeliverylocation() {
	return deliverylocation;
}
public void setDeliverylocation(Address deliverylocation) {
	this.deliverylocation = deliverylocation;
}
public String getExcepteddeliverydate() {
	return excepteddeliverydate;
}
public void setExcepteddeliverydate(String excepteddeliverydate) {
	this.excepteddeliverydate = excepteddeliverydate;
}
public int getPrice() {
	return price;
}
public void setPrice(int price) {
	this.price = price;
}
public Orders() {
	super();
}
public Orders( List<Products> pl, Customer c, Carrier cc, String orderstatus, String date, Address pickup,
		Address deliverylocation, String excepteddeliverydate, int price) {
	super();
	
	this.pl = pl;
	this.c = c;
	this.cc = cc;
	this.orderstatus = orderstatus;
	this.date = date;
	this.pickup = pickup;
	this.deliverylocation = deliverylocation;
	this.excepteddeliverydate = excepteddeliverydate;
	this.price = price;

}

@OneToMany
private List<Products> pl;
@ManyToOne(cascade = CascadeType.ALL)
@JsonIgnore
private Customer c;
@ManyToOne(cascade = CascadeType.ALL)
@JsonIgnore
private Carrier cc;
private String orderstatus;
private String date;
@ManyToOne(cascade = CascadeType.ALL)
private  Address pickup;
@ManyToOne(cascade = CascadeType.ALL)
private Address deliverylocation;
private String excepteddeliverydate;
private int price;

}
