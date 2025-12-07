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

import com.sk.Entity.Bag;
import com.sk.Service.BagService;

@RestController
@RequestMapping("/bag")
public class BagController {
	
	Bag bag;
	@Autowired
	BagService service;
	
	@PostMapping("/save")
	public Bag save(@RequestBody Bag bag) {
		return service.save(bag);
		
	}
	
	@GetMapping("/get")
	public List<Bag> get() {
		return service.get();
	}
	
	@DeleteMapping("/delete/{id}")
	public String delete(@PathVariable int id) {
		return service.delete(id);
	}
	
	@PutMapping("/update/{id}")
	public String update(@PathVariable int id,@RequestBody Bag bag) {
		return service.update(id,bag);
	}
	
	
	
	
	
	
	
}
