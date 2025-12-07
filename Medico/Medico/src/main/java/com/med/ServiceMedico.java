package com.med;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServiceMedico {
	
	@Autowired
	RepositoryMedico repo;

	public List<Medicine> get() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	public Medicine add(Medicine medicine) {
		// TODO Auto-generated method stub
		return repo.save(medicine);
	}

	public String delete(int id) {
		Medicine medicine = repo.findById(id).get();
		if(medicine!=null) {
			repo.deleteById(id);
			return "Medicine delete successfully...";
		}
		return "Medicine Not Found";
	}

	public String update(Medicine medicine, int id) {
		 Medicine medicine2 = repo.findById(id).get();
		 if(medicine2!=null) {
			 medicine2.setName(medicine.getName());
			 medicine2.setPrice(medicine.getPrice());
			 
			 repo.save(medicine2);
			 return "Medicine update Succesully";
		 }
			 
		return "Medicine Not Found";
	}

}
