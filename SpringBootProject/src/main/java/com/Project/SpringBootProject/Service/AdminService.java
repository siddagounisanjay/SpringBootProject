package com.Project.SpringBootProject.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.Project.SpringBootProject.Dto.AdminDto;
import com.Project.SpringBootProject.Dto.ResponseStructure;
import com.Project.SpringBootProject.Entitys.Address;
import com.Project.SpringBootProject.Entitys.Admin;
import com.Project.SpringBootProject.Entitys.Carrier;
import com.Project.SpringBootProject.Entitys.Orders;
import com.Project.SpringBootProject.Exception.AddressNotFoundException;
import com.Project.SpringBootProject.Exception.CapacityExceededException;
import com.Project.SpringBootProject.Exception.OrderNotFoundException;
import com.Project.SpringBootProject.Reposotiory.Addresrepo;
import com.Project.SpringBootProject.Reposotiory.Adminrepo;
import com.Project.SpringBootProject.Reposotiory.Carrierrepo;
import com.Project.SpringBootProject.Reposotiory.Orderrepo;

@Service
public class AdminService {

	@Autowired
	private Adminrepo ar;

	public void saveadd(Address a, int mob) {
	 Admin a1=  ar.findBymob(mob);
//	  a1.setAl(Arrays.asList(a));
	 a1.getAl().add(a);
	  ar.save(a1);
	  
	 
	
	}
	
	public void SaveAdm(AdminDto dt) {
		Admin a=new Admin();
		a.setName(dt.getName());
		a.setMob(dt.getMob());
		a.setMail(dt.getMail());
		
		ar.save(a);
		
	}

	public void deletea(int mob) {
		Admin a=ar.findBymob(mob);
		
		ar.delete(a);
	}
	@Autowired
	private Addresrepo arr;

	@Autowired
	private Orderrepo os;
	@Autowired
	private Carrierrepo cr;
	public ResponseStructure<Carrier> update(int id, int mob,int  adid)  {
	Orders o=os.findById(id).orElseThrow(()-> new OrderNotFoundException());
	Carrier c=cr.findBymobno(mob);
	o.setCc(c);
	o.setOrderstatus("confirmed");
	  Address a3= arr.findById(adid).orElseThrow(()->new AddressNotFoundException());
	o.setPickup(a3);
	os.save(o);
	c.getOl().add(o);
	cr.save(c);
	
	ResponseStructure<Carrier> c1=new ResponseStructure<Carrier>();
	c1.setData(c);
	c1.setMessage("updated sucess");
	c1.setStatuscode(HttpStatus.OK.value());
	return c1;
	
	
	
	
	
	
		
	}

	

	


}
