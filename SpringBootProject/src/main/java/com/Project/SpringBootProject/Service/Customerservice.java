package com.Project.SpringBootProject.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cglib.core.Local;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.Project.SpringBootProject.Dto.CustomerDto;
import com.Project.SpringBootProject.Dto.ResponseStructure;
import com.Project.SpringBootProject.Entitys.Address;
import com.Project.SpringBootProject.Entitys.Admin;
import com.Project.SpringBootProject.Entitys.Customer;
import com.Project.SpringBootProject.Entitys.Orders;
import com.Project.SpringBootProject.Entitys.Products;
import com.Project.SpringBootProject.Reposotiory.Customerrepo;
import com.Project.SpringBootProject.Reposotiory.Orderrepo;

@Service
public class Customerservice {

	@Autowired
	private Customerrepo csrepo;
//	public void SaveCustomer(Customer c) {
//		csrepo.save(c);
//	}

	public void saves(CustomerDto d) {
		Customer c=new Customer();
		List<Address> a=Arrays.asList(d.getAdd());
	    c.setAddress(a);
		c.setName(d.getName());
		c.setMob(d.getMob());
		c.setMail(d.getMail());
	    csrepo.save(c);
	}

	public ResponseStructure<List<Products>> GetC(int mob) {
		 List<Products> p= csrepo.findBymob(mob).getCart();
		ResponseStructure<List<Products>> cr=new ResponseStructure<>();
		cr.setStatuscode(HttpStatus.OK.value());
		cr.setMessage("data found");
		cr.setData(p);
		return cr;
		
		
	}

	
//	public ResponseStructure<Orders> place(int mob, int deliveryadd) {
//	Customer c=	csrepo.findBymob(mob);
//	List<Products>  p1=c.getCart();
//	Orders o=new Orders();
//    o.setC(c);
//    for(Address a:c.getAddress()) {
//    	if(deliveryadd==a.getId()) {
//    		o.setDeliverylocation(a);
//    	}
//    }
//    o.setPl(p1);
//    o.setDate(LocalDate.now().toString());
//    o.setExcepteddeliverydate(o.getDate()+2);
//    o.setOrderstatus("pending");
//    float price=0;
//    for(Products p2:c.getCart()) {
//    	price+=p2.getPriceperunit();
//    	p2.setQuantity(p2.getQuantity()-1);
//    }
//    c.getCart().clear();
//    or.save(o);
//    ResponseStructure<Orders> ro=new ResponseStructure<Orders>();
//    ro.setStatuscode(HttpStatus.OK.value());
//    ro.setMessage("order placed sucess");
//    ro.setData(o);
//    return ro;
//		
//	}
	@Autowired
	private Orderrepo or;

	public ResponseStructure<Orders> place(int mob, int deliveryadd) {
		Customer c=	csrepo.findBymob(mob);
		Orders o=new Orders();
	    for(Address a:c.getAddress()) {
	    	if(deliveryadd==a.getId()) {
	    		o.setDeliverylocation(a);
	    	}
	    }
	    List<Products> p5=c.getCart();
		o.setPl(new ArrayList<Products>(p5));
	    o.setC(c);

	    o.setDate(LocalDate.now().toString());
	    o.setExcepteddeliverydate(LocalDate.now().plusDays(2).toString());
	    o.setOrderstatus("pending");
	    float price=0;
	    for(Products p2:c.getCart()) {
	    	
	    	p2.setQuantity(p2.getQuantity()-1);
	    }
	    
	    c.getCart().clear();
	     or.save(o);
	    ResponseStructure<Orders> ro=new ResponseStructure<Orders>();
	    ro.setStatuscode(HttpStatus.OK.value());
	    ro.setMessage("order placed sucess");
	    ro.setData(o);
	    return ro;
			
		}

	
	
}
