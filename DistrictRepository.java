package com.AddressRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entity.Address.District;


public interface DistrictRepository extends JpaRepository<District, Long>{
	
	List<District>findByNameIsNotNullAndNameNotOrderByNameAsc(String name);
	List<District> findAllByOrderByNameAsc();
}
