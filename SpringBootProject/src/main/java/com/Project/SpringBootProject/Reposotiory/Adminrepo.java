package com.Project.SpringBootProject.Reposotiory;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;


import com.Project.SpringBootProject.Entitys.Admin;


public interface Adminrepo extends JpaRepository<Admin,Integer > {

	Admin findBymob(int mob);

	


}
