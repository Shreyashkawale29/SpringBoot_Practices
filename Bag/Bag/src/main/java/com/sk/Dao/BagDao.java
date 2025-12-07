package com.sk.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.sk.Entity.Bag;
import com.sk.Repo.BagRepo;

@Repository
public class BagDao {
	
	@Autowired
	BagRepo repo;

	public Bag save(Bag bag) {
		return repo.save(bag);
	}

	public List<Bag> get() {
		
		return repo.findAll();
	}

	public String delete(int id) {
		 Bag bag = repo.findById(id).get();
		 if(bag!=null) {
			repo.deleteById(id);
			return "Bag delete successfully...";
		}
		return "Bag Not Found with ID";
	}

	public String upadte(int id, Bag bag) {
		
		Bag bag2 =repo.findById(id).get();
		if(bag2!=null) {
			bag2.setName(bag.getName());
			bag2.setPrice(bag.getPrice());
			
			repo.save(bag2);
			return "Bag update Successfully...";
		}
		return "Bag Not Found with ID";
	}
}
