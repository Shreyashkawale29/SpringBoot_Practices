package com.hp;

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

@RestController
@RequestMapping("/hp")
@CrossOrigin("*")
public class Controller {
	
	@Autowired
	Service service;
	
	@GetMapping("/get")
	public List<Patient> getList(){
		return service.getList();
	}
	
	@PostMapping("/add")
	public Patient addPatient(@RequestBody Patient patient) {
		return service.addPatient(patient);
	}
	
	@DeleteMapping("/delete/{id}")
	public String deletePatient(@PathVariable int id) {
		return service.deletePatient(id);
	}
	
	@PutMapping("/update/{id}")
	public String updatePatient(@RequestBody Patient patient, @PathVariable int id) {
		return service.updatePatient(patient,id);
	}

}
