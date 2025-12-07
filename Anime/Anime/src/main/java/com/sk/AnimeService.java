package com.sk;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AnimeService {

    @Autowired
    AnimeDao dao;

    public Anime create(Anime anime) {
        return dao.create(anime);
    }

	public List<Anime> get() {
		// TODO Auto-generated method stub
		return dao.get();
	}

	public String delete(int id) {
		// TODO Auto-generated method stub
		return dao.delete(id);
	}

	public String update(int id, Anime anime) {
		// TODO Auto-generated method stub
		return dao.update(id, anime);
	}
}
