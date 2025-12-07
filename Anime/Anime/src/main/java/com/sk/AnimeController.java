package com.sk;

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

@RestController
@RequestMapping("/anime")
public class AnimeController {

    @Autowired
    AnimeService service;

    @PostMapping("/save")
    public Anime create(@RequestBody Anime anime){
        return service.create(anime);
    }
    
    @GetMapping("/get")
    public List<Anime> get(){
    	return service.get();
    }
    
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
    	return service.delete(id);
    }
    
    @PutMapping("/update/{id}")
    public String update(@PathVariable int id,@RequestBody Anime anime) {
    	return service.update(id, anime);
    	
    }
    
    
}
