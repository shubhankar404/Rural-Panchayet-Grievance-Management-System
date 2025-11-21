package com.AddressRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entity.Address.Panchyet;

public interface PanchyetRepository extends JpaRepository<Panchyet ,Long>{
	
	List<Panchyet> findByNameIsNotNullAndNameNotOrderByNameAsc(String name);
	List<Panchyet> findByBlockIdOrderByNameAsc(Long blockId);
	

}
