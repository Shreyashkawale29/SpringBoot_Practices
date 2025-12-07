package com.hp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

@org.springframework.stereotype.Service
public class Service {
	
	@Autowired
	Repository repo;

	public List<Patient> getList() {
		
		return repo.findAll();
	}

	public Patient addPatient(Patient patient) {
		// TODO Auto-generated method stub
		return repo.save(patient);
	}

	public String deletePatient(int id) {
		Patient patient = repo.findById(id).get();
		if(patient!=null) {
			repo.deleteById(id);
			return "Delete Patient Successfully...";
		}
		return "Petient Not Found With ID";
	}

	public String updatePatient(Patient patient, int id) {
		Patient patient2 = repo.findById(id).get();
		if(patient2!=null) {
			patient2.setName(patient.getName());
			patient2.setGender(patient.getGender());
			patient2.setAge(patient.getAge());
			repo.save(patient2);
			return "Patient data update successfully";
		}
		return "Patient Not Found with this ID";
	}

}
