package com.AddressRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entity.Address.Village;

public interface VillageRepository extends JpaRepository<Village,  Long >{
	
	List<Village>findByNameIsNotNullAndNameNotOrderByNameAsc(String name);
	List<Village> findByPanchyetIdOrderByNameAsc(Long panchyetId);

}
