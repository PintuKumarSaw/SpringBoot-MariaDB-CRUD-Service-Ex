package com.SpringbootServicedemo.springbootservice.demo;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Service // there is no need to created seperate flie as interface for this is valid
public class EmployeService {

	@Autowired
	EmployeRepository erepo;

	// Single Data saved
	public Employe addEmploye(Employe employe) {
		return erepo.save(employe);

	}

	// Multiple Data saved
	List<Employe> addEmploye(List<Employe> employe) {
		return erepo.saveAll(employe);
	}

	//Show All Data At a Time
	public List<Employe> allemp() {
		return erepo.findAll();
	}

	//Show  Single Data At a time by id
	public Optional<Employe> getById(int id) {
		return erepo.findById(id);
	}

	//All Data Are Update
	public Employe update(int id, Employe employe)
	{
		Employe ee=erepo.findById(id).get();
		ee.setCity(employe.getCity());
		ee.setName(employe.getName());
		ee.setSalary(employe.getSalary());		
		return erepo.save(employe);
	}

	
	
	//particular Data Update
	public Employe patchUpadate(Employe employe, int id)
	{
		Employe ee=erepo.findById(id).get();
		ee.setName(employe.getName());
		ee.setSalary(employe.getSalary());
		return erepo.save(employe);
		
	}
	

}
