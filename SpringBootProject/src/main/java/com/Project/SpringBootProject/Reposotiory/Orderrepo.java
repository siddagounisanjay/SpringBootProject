package com.Project.SpringBootProject.Reposotiory;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Project.SpringBootProject.Entitys.Admin;
import com.Project.SpringBootProject.Entitys.Orders;

public interface Orderrepo extends JpaRepository<Orders, Integer> {
	
}
