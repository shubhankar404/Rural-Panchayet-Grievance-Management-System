package com.user.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entity.user.superAdmin;

public interface SuperAdminRepository extends JpaRepository<superAdmin, Long>{
	
	boolean existsByEmail(String email);
	boolean existsByMobile(String mobile);
	Optional<superAdmin>findByEmail(String string);
	

}
