package com.yog.test.springbootdatajpamanytooneex.repository;

import com.yog.test.springbootdatajpamanytooneex.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;


public interface DepartmentRepository extends JpaRepository<Department, Integer> {

}
