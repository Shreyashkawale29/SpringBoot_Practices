package com.sk.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.sk.Entity.Employee;
import com.sk.Repository.EmployeeRepository;

@Repository
public class EmployeeDao {
	
	@Autowired
	EmployeeRepository repo;

	public Employee save(Employee employee) {
		// TODO Auto-generated method stub
		return repo.save(employee);
	}

	public List<Employee> get() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	public String delete(int id) {
		Employee employee = repo.findById(id).get();
		
		if(employee!=null) {
			repo.deleteById(id);
			return "Delete Employee uccessfully...";
		}
		return "Employee Not Found with This Id...";
	}

	public String update(int id, Employee employee) {
		Employee employee1 = repo.findById(id).get();
		if(employee1!=null) {
			employee1.setName(employee.getName());
			employee1.setMobile(employee.getMobile());
			employee1.setDepartment(employee1.getDepartment());
			employee1.setSalary(employee.getSalary());
			employee1.setAddress(employee.getAddress());
			
			repo.save(employee1);
			return "Employee update Successfully..";
		}
		
		return "Employee Not Found with this ID";
	}

}
