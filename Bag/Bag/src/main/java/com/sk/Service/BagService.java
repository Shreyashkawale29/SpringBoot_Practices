package com.sk.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sk.Dao.BagDao;
import com.sk.Entity.Bag;

@Service
public class BagService {
	
	@Autowired
	BagDao dao;
	public Bag save(Bag bag) {
		// TODO Auto-generated method stub
		return dao.save(bag);
	}
	public List<Bag> get() {
		// TODO Auto-generated method stub
		return dao.get();
	}
	public String delete(int id) {
		// TODO Auto-generated method stub
		return dao.delete(id);
	}
	public String update(int id, Bag bag) {
		// TODO Auto-generated method stub
		return dao.upadte(id,bag);
	}
}
