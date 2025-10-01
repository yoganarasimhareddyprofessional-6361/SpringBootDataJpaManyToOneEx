package com.yog.test.springbootdatajpamanytooneex.repository;

import com.yog.test.springbootdatajpamanytooneex.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;


public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

}