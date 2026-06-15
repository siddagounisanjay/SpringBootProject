package com.Project.SpringBootProject.Reposotiory;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Project.SpringBootProject.Entitys.Carrier;

public interface Carrierrepo extends JpaRepository<Carrier, Integer>{

	Carrier findBymobno(int mob);

}
