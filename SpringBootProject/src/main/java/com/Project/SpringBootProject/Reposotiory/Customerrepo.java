package com.Project.SpringBootProject.Reposotiory;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Project.SpringBootProject.Entitys.Customer;
@Repository
public interface Customerrepo extends JpaRepository<Customer, Integer> {

   Customer findBymob(int mob);

}
