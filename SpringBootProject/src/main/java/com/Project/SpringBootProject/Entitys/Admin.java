package com.Project.SpringBootProject.Entitys;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
@Entity
public class Admin {
@Id
@GeneratedValue(strategy = GenerationType.AUTO)	
private int id;
private String name;
private int mob;
private String mail;
@OneToMany(cascade = CascadeType.ALL)
private List<Address> al;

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
public int getMob() {
	return mob;
}
public void setMob(int mob) {
	this.mob = mob;
}
public String getMail() {
	return mail;
}
public void setMail(String mail) {
	this.mail = mail;
}
public List<Address> getAl() {
	return al;
}
public void setAl(List<Address> al) {
	this.al = al;
}
public Admin() {
	super();
}
public Admin( String name, int mob, String mail, List<Address> al) {
	super();
	
	this.name = name;
	this.mob = mob;
	this.mail = mail;
	this.al = al;
}


}
