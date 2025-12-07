package com.store;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;

@Service
public class StoreService {
	
	@Autowired
	StoreRepository repository;

	public Store save(Store store) {
		
		return repository.save(store);
	}

	public List<Store> get() {
		
		return repository.findAll();
	}

	
	public String delete(int id) {
		Store store =  repository.findById(id).get();
		if(store!=null) {
			repository.deleteById(id);
			return "Product delete Successfully...";
		}
		return "Product Not Found With ID";
	}

	public String upadte(Store store, int id) {
		Store store1 =  repository.findById(id).get();
		
		if(store1!=null) {
			store1.setCategory(store.getCategory());
			store1.setProduct(store.getProduct());
			store1.setPrice(store.getPrice());
			
			repository.save(store1);
			return "Product update Successfully...";
		}
		return "product not found with ID";
		
	}

	public Optional<Store> getStooreById(int id) {
		
		return repository.findById(id);
	}

}
