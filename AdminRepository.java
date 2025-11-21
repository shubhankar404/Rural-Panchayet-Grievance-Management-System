package com.user.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entity.Address.Panchyet;
import com.entity.user.Admin;
import com.entity.user.User;

public interface AdminRepository extends JpaRepository<Admin, Long>{
	
	boolean existsByEmail(String email);
	boolean existsByMobile(String mobile);
	Optional<Admin>findByEmail(String email);
	
	

}
