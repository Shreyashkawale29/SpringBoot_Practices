package com.med;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/med")
public class ControllerMedico {
	
	@Autowired
	ServiceMedico service;
	
	@GetMapping("/get")
	public List<Medicine> get(){
		return service.get();
	}
	
	@PostMapping("/add")
	public Medicine add(@RequestBody Medicine medicine) {
		return service.add(medicine);
	}
	
	@DeleteMapping("/delete/{id}")
	public String delete(@PathVariable int id) {
		return service.delete(id);
	}
	
	@PutMapping("/update/{id}")
	public String update(@RequestBody Medicine medicine,@PathVariable int id) {
		return service.update(medicine,id);
	}

}
