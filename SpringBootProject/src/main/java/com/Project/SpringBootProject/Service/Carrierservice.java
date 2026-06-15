package com.Project.SpringBootProject.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.Project.SpringBootProject.Dto.Carrierdto;
import com.Project.SpringBootProject.Dto.ResponseStructure;
import com.Project.SpringBootProject.Entitys.Carrier;
import com.Project.SpringBootProject.Entitys.Orders;
import com.Project.SpringBootProject.Reposotiory.Carrierrepo;

import jakarta.persistence.criteria.Order;

@Service
public class Carrierservice {

	@Autowired
	private Carrierrepo cr;
	
	public void savecarr(Carrierdto c) {
		Carrier c1=new Carrier();
		
		c1.setName(c.getName());
		c1.setMobno(c.getMob());
		c1.setMail(c.getMail());
		
		cr.save(c1);
		
	}

	public ResponseStructure<List<Orders>> getCarrier(int mob) {
		Carrier c=cr.findBymobno(mob);
		List<Orders> o=c.getOl();
//		return o;
		ResponseStructure<List<Orders>> o1=new ResponseStructure<>();
		o1.setData(o);
		o1.setMessage("data of orders");
		o1.setStatuscode(HttpStatus.OK.value());
		return o1;
		
		
	}

	public void updateconf(int id, int otp) {
		
		
	}

	

	

	

	

	
	
	
}
