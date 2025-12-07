package com.sk.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.sk.Entity.Employee;
import com.sk.Service.EmployeeService;

@RestController
@RequestMapping("/emp")
@CrossOrigin("*")
public class EmployeeController {
	
	@Autowired
	EmployeeService service;
	
	@PostMapping("/save")
	public Employee save(@RequestBody Employee employee) {
		return service.save(employee);
	}
	
	@GetMapping("/get")
	public List<Employee> get(){
		return service.get();
	}
	
	@DeleteMapping("/delete/{id}")
	public String delete(@PathVariable int id) {
		return service.delete(id);
		
	}
	
	@PutMapping("/update/{id}")
	public String update(@PathVariable int id, @RequestBody Employee employee) {
		return service.update(id, employee);
	}
	
	
	
	
	

}
