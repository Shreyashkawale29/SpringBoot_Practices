package com.sk.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sk.Dao.EarthDao;
import com.sk.Entity.Earth;

@Service
public class EarthService {
	
	@Autowired
	EarthDao dao;

	public Earth save(Earth earth) {
		
		return dao.save(earth);
	}

	public List<Earth> get() {
		// TODO Auto-generated method stub
		return dao.get();
	}

	public String delete(int id) {
		// TODO Auto-generated method stub
		return dao.delete(id);
	}

	public String update(int id, Earth earth) {
		// TODO Auto-generated method stub
		return dao.update(id,earth);
	}

}
