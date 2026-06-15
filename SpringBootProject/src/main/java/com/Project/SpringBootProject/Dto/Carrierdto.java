package com.Project.SpringBootProject.Dto;

public class Carrierdto {

	private String name;
	private int mob;
	private String mail;
	public Carrierdto(String name, int mob, String mail) {
		super();
		this.name = name;
		this.mob = mob;
		this.mail = mail;
	}
	public Carrierdto() {
		super();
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
	
}
