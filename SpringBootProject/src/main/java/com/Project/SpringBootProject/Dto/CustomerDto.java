package com.Project.SpringBootProject.Dto;

import com.Project.SpringBootProject.Entitys.Address;

public class CustomerDto {
 private String name;
 private int mob;
 private String mail;
 private Address add;
 @Override
public String toString() {
	return "CustomerDto [name=" + name + ", mob=" + mob + ", mail=" + mail + ", add=" + add + "]";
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
 public Address getAdd() {
	return add;
 }
 public void setAdd(Address add) {
	this.add = add;
 }
 public CustomerDto() {
	super();
}
 public CustomerDto(String name, int mob, String mail, Address add) {
	super();
	this.name = name;
	this.mob = mob;
	this.mail = mail;
	this.add = add;
 }
}
