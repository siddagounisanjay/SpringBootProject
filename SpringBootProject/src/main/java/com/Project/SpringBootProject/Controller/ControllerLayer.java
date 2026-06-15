package com.Project.SpringBootProject.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Project.SpringBootProject.Dto.AdminDto;
import com.Project.SpringBootProject.Entitys.Address;
import com.Project.SpringBootProject.Entitys.Admin;
import com.Project.SpringBootProject.Entitys.Customer;
import com.Project.SpringBootProject.Service.Addreservice;
import com.Project.SpringBootProject.Service.AdminService;
import com.Project.SpringBootProject.Service.Customerservice;


@RestController
public class ControllerLayer {

	
	
//	@Autowired
//	private Customerservice cs;
	
//	@PostMapping("/savecustomer")
//	public void Save(@RequestBody Customer c) {
//		cs.SaveCustomer(c);
//	}

	
	@Autowired AdminService as;
	@PostMapping("/saveadmin")
	public void Saveadmin(@RequestBody AdminDto dt ) {
		as.SaveAdm(dt);}
	 
//	@Autowired Addreservice ad;
//	@PostMapping("/savead/{mob}")
//	public void saveadd(@RequestBody Address a,@PathVariable int mob) {
//		ad.saveadd(a,mob);
//	}
	
//	@PostMapping("/getmap")
//	public void op(@RequestBody Address a,@RequestParam int mob) {
//		 as.saveadd(a, mob);
//	}
//	
	
//	
//	@PostMapping("saveadmin")
//	public void savead(@RequestBody Address a,@RequestParam int mob) {
//		as.saveadd(a,mob);
//		
//	}
	
	@DeleteMapping("/delete")
	public void delete(@RequestParam int mob) {
		as.deletea(mob);
	}
	
	

}
