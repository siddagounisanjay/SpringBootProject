package com.Project.SpringBootProject.Reposotiory;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Project.SpringBootProject.Entitys.Address;
@Repository
public interface Addresrepo extends JpaRepository<Address, Integer>{

}
