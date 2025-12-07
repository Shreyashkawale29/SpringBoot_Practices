package com.sk.Controller;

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

import com.sk.Entity.Earth;
import com.sk.Service.EarthService;

@RestController
@RequestMapping("/space")
public class EarthController {
	
	@Autowired
	EarthService service;
	
	@PostMapping("/save")
	public Earth save(@RequestBody Earth earth) {
		
		return service.save(earth);
		
	}
	
	@GetMapping("/get")
	public List<Earth> get(){
		return service.get();
		
	}
	
	@DeleteMapping("/delete/{id}")
	public String delete(@PathVariable int id) {
		return service.delete(id);
		
	}
	
	@PutMapping("/update/{id}")
	public String update(@PathVariable int id,@RequestBody Earth earth) {
		return service.update(id,earth);
		
	}
	
	

}
