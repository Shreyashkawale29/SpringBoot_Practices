package com.sk;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Anime {

    @Id
    private int id;
    private String name;
    private String type;
    private int season;
    private int episode;

    public Anime(int id, String name, String type, int season, int episode) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.season = season;
        this.episode = episode;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getSeason() {
        return season;
    }

    public void setSeason(int season) {
        this.season = season;
    }

    public int getEpisode() {
        return episode;
    }

    public void setEpisode(int episode) {
        this.episode = episode;
    }

    @Override
    public String toString() {
        return "Anime{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", season=" + season +
                ", episode=" + episode +
                '}';
    }

	public Anime() {
		super();
		// TODO Auto-generated constructor stub
	}
    
}
