package com.sk.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.sk.Entity.Earth;
import com.sk.Repository.EarthRepository;

@Repository
public class EarthDao {
	
	@Autowired
	EarthRepository repo;

	public Earth save(Earth earth) {
		
		return repo.save(earth);
	}

	public List<Earth> get() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	public String delete(int id) {
		Earth myearth = repo.findById(id).get();
		if(myearth!=null) {
			repo.deleteById(id);
			return "Record delete Successfully...";
		}
		
		return "Record Not Found with ID";
	}

	public String update(int id, Earth earth) {
		
		Earth earth2 = repo.findById(id).get();
		if(earth2!=null) {
			earth2.setCountry(earth.getCountry());
			earth2.setPopulation(earth.getPopulation());
			
			repo.save(earth2);
			return "Data Update Successfully...";
		}
		
		return "Data Not Found with ID";
	}
	

}
