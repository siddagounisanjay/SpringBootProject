package com.Project.SpringBootProject.Entitys;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.OneToMany;
@Entity
public class Carrier {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
private int id;
private String name;
private int mobno;
private String mail;
private int capacity;
@OneToMany
private List<Orders> ol;

public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public int getMobno() {
	return mobno;
}
public void setMobno(int mobno) {
	this.mobno = mobno;
}
public String getMail() {
	return mail;
}
public void setMail(String mail) {
	this.mail = mail;
}
public int getCapacity() {
	return capacity;
}
public void setCapacity(int capacity) {
	this.capacity = capacity;
}
public List<Orders> getOl() {
	return ol;
}
public void setOl(List<Orders> ol) {
	this.ol = ol;
}
public Carrier() {
	super();
}
public Carrier( String name, int mobno, String mail, int capacity, List<Orders> ol) {
	super();
	
	this.name = name;
	this.mobno = mobno;
	this.mail = mail;
	this.capacity = capacity;
	this.ol = ol;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
}
