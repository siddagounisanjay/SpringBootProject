package com.Project.SpringBootProject.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Project.SpringBootProject.Dto.Carrierdto;
import com.Project.SpringBootProject.Dto.CustomerDto;
import com.Project.SpringBootProject.Dto.ProductDto;
import com.Project.SpringBootProject.Dto.ResponseStructure;
import com.Project.SpringBootProject.Entitys.Address;
import com.Project.SpringBootProject.Entitys.Carrier;
import com.Project.SpringBootProject.Entitys.Orders;
import com.Project.SpringBootProject.Entitys.Products;
import com.Project.SpringBootProject.Service.AdminService;
import com.Project.SpringBootProject.Service.Carrierservice;
import com.Project.SpringBootProject.Service.Customerservice;
import com.Project.SpringBootProject.Service.OrderService;
import com.Project.SpringBootProject.Service.Productservice;

@RestController
public class Controller1 {

@Autowired
	private Customerservice cs;
	
	@PostMapping("savecus")
	public void Customerdata(@RequestBody CustomerDto d) {
		 cs.saves(d);
	}
//	
	@Autowired
	private  Carrierservice cc;
	@PostMapping("carsave")
	public void Carriersave(@RequestBody Carrierdto c) {
		cc.savecarr(c);
	}
	
	@Autowired
	private Productservice ps;
	@PostMapping("product")
	public void  psave(@RequestBody ProductDto p) {
		ps.save(p);
	}
	
//	@PatchMapping("/updateproduct")
//	public void uproduct(@RequestParam int id,@RequestParam String s) {
//		ps.updatep(id,s);
//	}
	
	@GetMapping("prodget")
	public ResponseStructure<List<Products>> Get(@RequestParam String status) {
		return ps.getData(status);
	}
	
	@PostMapping("/cart")
	public void productcart(@RequestParam int mob,@RequestParam int id) {
		ps.savecart(mob,id);
	}
	
	@GetMapping("/getcart")
	public ResponseStructure<List<Products>> Cart(@RequestParam int mob) {
		return cs.GetC(mob);
	}
	@Autowired
	private OrderService os;
	@PostMapping("/placeorder")
	public ResponseStructure<Orders> placeorder(@RequestParam int mob,@RequestParam int deliveryadd) {
		return cs.place(mob,deliveryadd);
	}
	@Autowired
	private AdminService as;
	@PatchMapping("/setcarrier")
	public ResponseStructure<Carrier> setcarrier(@RequestParam int id,@RequestParam int mob,@RequestParam int  adid) {
		return as.update(id,mob,adid);
	}
	
	@GetMapping("Carrierget")
	public ResponseStructure<List<Orders>> GetC(@RequestParam int mob) {
		return cc.getCarrier(mob);
	}
	@PatchMapping("deliveryconform")
	public void Conform(@RequestParam int id,@RequestParam int otp) {
		cc.updateconf(id,otp);
	}
	
}
