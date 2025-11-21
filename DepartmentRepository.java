package com.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entity.user.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

}
