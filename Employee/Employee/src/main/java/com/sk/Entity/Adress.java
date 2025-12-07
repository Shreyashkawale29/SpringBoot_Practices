package com.sk.Entity;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Id;

@Embeddable
public class Adress {
	
	@Id
	private int id;
	private String roadName;
	private int pincode;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getRoadName() {
		return roadName;
	}
	public void setRoadName(String roadName) {
		this.roadName = roadName;
	}
	public int getPincode() {
		return pincode;
	}
	public void setPincode(int pincode) {
		this.pincode = pincode;
	}
	@Override
	public String toString() {
		return "Adress [id=" + id + ", roadName=" + roadName + ", pincode=" + pincode + "]";
	}
	public Adress(int id, String roadName, int pincode) {
		super();
		this.id = id;
		this.roadName = roadName;
		this.pincode = pincode;
	}
	public Adress() {
		super();
		// TODO Auto-generated constructor stub
	}
	

}
