package com.Project.SpringBootProject.Exception;

import org.apache.catalina.startup.ClassLoaderFactory.Repository;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.Project.SpringBootProject.Dto.ResponseStructure;
import com.Project.SpringBootProject.Entitys.Customer;

@RestControllerAdvice
public class GlobalException {

	@ExceptionHandler(CustException.class)
	public  ResponseEntity<ResponseStructure<String>> GlobalException() {
		ResponseStructure<String> c=new ResponseStructure<String>();
		c.setStatuscode(HttpStatus.NOT_FOUND.value());
		c.setMessage("cust not found");
		c.setData("Not Found");
		return new  ResponseEntity<ResponseStructure<String>>(c,HttpStatus.NOT_FOUND);
	}
	
	
}
