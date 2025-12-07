package com.sk.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sk.Dao.EmployeeDao;
import com.sk.Entity.Employee;

@Service
public class EmployeeService {
	
	@Autowired
	EmployeeDao dao;

	public Employee save(Employee employee) {
		// TODO Auto-generated method stub
		return dao.save(employee);
	}

	public List<Employee> get() {
		// TODO Auto-generated method stub
		return dao.get();
	}

	public String delete(int id) {
		// TODO Auto-generated method stub
		return dao.delete(id);
	}

	public String update(int id, Employee employee) {
		// TODO Auto-generated method stub
		return dao.update(id, employee);
	}

}
