package com.Project.SpringBootProject.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Project.SpringBootProject.Reposotiory.Orderrepo;

@Service
public class OrderService {

	@Autowired
	private Orderrepo or;
}
