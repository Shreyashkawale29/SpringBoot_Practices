package com.store;

import java.util.List;
import java.util.Optional;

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
@RequestMapping("/store")
@CrossOrigin("*")
public class StoreController {
	
	@Autowired
	StoreService service;
	
	@PostMapping("/save")
	public Store save(@RequestBody Store store) {
		return service.save(store);
	}
	
	@GetMapping("/get")
	public List<Store> get(){
		return service.get();
	}
	
	@DeleteMapping("/delete/{id}")
	public String delete(@PathVariable int id) {
		return service.delete(id);
	}
	
	@PutMapping("/update/{id}")
	public String update(@RequestBody Store store, @PathVariable int id) {
		return service.upadte(store,id);
	}
	
	@GetMapping("/product/{id}")
	public Optional<Store> getStooreById(@PathVariable int id) {
		return service.getStooreById(id);
	}

}
