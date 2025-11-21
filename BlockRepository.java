package com.AddressRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entity.Address.Block;

public interface BlockRepository extends JpaRepository<Block,Long>{
	List<Block> findByNameIsNotNullAndNameNotOrderByNameAsc(String name);
	List<Block> findByDistrictIdOrderByNameAsc(Long districtId);

}
