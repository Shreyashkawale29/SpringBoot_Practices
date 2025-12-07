package com.sk.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sk.Entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

}
