package com.Project.SpringBootProject.Reposotiory;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Project.SpringBootProject.Entitys.Products;
@Repository
public interface Productrepo extends JpaRepository<Products, Integer>{

	



	List<Products> findByavaliabiltystatus(String status);

}
