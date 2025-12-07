package com.sk;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.DeleteMapping;

@Repository
public class AnimeDao {

    @Autowired
    AnimeRepository repo;

    public Anime create(Anime anime) {
        return repo.save(anime);
    }

	public List<Anime> get() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	
	public String delete(int id) {
		Anime anime  = repo.findById(id).get();
		if(anime!=null) {
			repo.deleteById(id);
			return "Anime delete successfully...";
			
		}
		return "Anime Not Found with ID";
	}

	public String update(int id, Anime anime) {
		Anime anime2 = repo.findById(id).get();
		if(anime2!=null) {
			anime2.setName(anime.getName());
			anime2.setType(anime.getType());
			anime2.setSeason(anime.getSeason());
			anime2.setEpisode(anime.getEpisode());
			
			repo.save(anime2);
			return "Anime update successfully..";
		}
		return "Anime Not Found with ID";
	}
	
	
}
