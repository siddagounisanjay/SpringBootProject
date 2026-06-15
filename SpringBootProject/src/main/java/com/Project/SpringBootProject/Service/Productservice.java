package com.Project.SpringBootProject.Service;

import java.util.Arrays;
import java.util.List;

import org.apache.catalina.startup.ClassLoaderFactory.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.Project.SpringBootProject.Dto.ProductDto;
import com.Project.SpringBootProject.Dto.ResponseStructure;
import com.Project.SpringBootProject.Entitys.Customer;
import com.Project.SpringBootProject.Entitys.Products;
import com.Project.SpringBootProject.Exception.ProductsNotFoundException;
import com.Project.SpringBootProject.Reposotiory.Customerrepo;
import com.Project.SpringBootProject.Reposotiory.Productrepo;
@Service
public class Productservice {

	@Autowired
	private Productrepo pr;
	@Autowired
	private Customerrepo csrepo;

	public void save(ProductDto p) {
		Products p1=new Products();
		p1.setBrandname(p.getBrandname());
		p1.setCategory(p.getCategory());
		p1.setName(p.getName());
		p1.setQuantity(p.getQuantity());
		p1.setDescription(p.getDescription());
		
		pr.save(p1);
		
	}

//	public void updatep(int id, String s) {
//	Products p2=pr.findById(id).get();
//	p2.setAvaliabiltystatus(s);
//	pr.save(p2);
//		
//	}

	public ResponseStructure<List<Products>> getData(String status) {
		List<Products> p=pr.findByavaliabiltystatus(status);
		ResponseStructure<List<Products>> p1=new ResponseStructure<>();
		p1.setStatuscode(HttpStatus.OK.value());
		p1.setMessage("data found");
		p1.setData(p);
		return p1;
		
	}

	public void savecart(int mob, int id) {
	       Products p=	pr.findById(id).orElseThrow(()->new ProductsNotFoundException());
	
	        Customer c=csrepo.findBymob(mob);
	        c.getCart().add(p);
	       csrepo.save(c);
	}
	
	
	
}
