package com.Project.SpringBootProject.Entitys;

import java.util.List;

import org.hibernate.annotations.AnyDiscriminatorImplicitValues.Strategy;

import jakarta.annotation.Generated;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
@Entity
public class Customer {
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	private String name;
	private int mob;
	private String  mail;
	@OneToMany(cascade = CascadeType.ALL)
	private List<Address> address;
	@OneToMany(cascade = CascadeType.ALL)
	private List<Orders> orders;
	@OneToMany(cascade = CascadeType.ALL)
	private List<Products> cart;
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
	public List<Address> getAddress() {
		return address;
	}
	public void setAddress(List<Address> address) {
		this.address = address;
	}
	public List<Orders> getOrders() {
		return orders;
	}
	public void setOrders(List<Orders> orders) {
		this.orders = orders;
	}
	public List<Products> getCart() {
		return cart;
	}
	public void setCart(List<Products> cart) {
		this.cart = cart;
	}
public Customer() {
		super();
	}
public Customer( String name, int mob, String mail, List<Address> address, List<Orders> orders,
			List<Products> cart) {
		super();
		
		this.name = name;
		this.mob = mob;
		this.mail = mail;
		this.address = address;
		this.orders = orders;
		this.cart = cart;
	}

}
