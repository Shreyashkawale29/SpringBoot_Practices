package com.sk.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Earth {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	private String country;
	private int population;
	public Earth() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Earth(int id, String country, int population) {
		super();
		this.id = id;
		this.country = country;
		this.population = population;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public int getPopulation() {
		return population;
	}
	public void setPopulation(int population) {
		this.population = population;
	}
	@Override
	public String toString() {
		return "Earth [id=" + id + ", country=" + country + ", population=" + population + "]";
	}
	
	
	

}
