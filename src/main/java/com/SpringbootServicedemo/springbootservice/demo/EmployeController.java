package com.SpringbootServicedemo.springbootservice.demo;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeController {

	@Autowired
	EmployeService eserv;

	@RequestMapping("/test")
	public String Test() {
		return ("Welcome to service Page");
	}

	// Single data Saved
	@RequestMapping("/save/employe") // single employee
	public String save(@RequestBody Employe employee) {
		eserv.addEmploye(employee);
		return "Data Saved by Postman"; // Service is manipulated here

	}

	// Multiple data saved at a time
	@RequestMapping("/save/employees")
	public List<Employe> addEmploye(@RequestBody List<Employe> employe) {
		return eserv.addEmploye(employe);

	}

	// Show All Data
	@RequestMapping("/all")
	public List<Employe> show() {
		return eserv.allemp();
	}

	@RequestMapping("/byid/{id}")
	public Optional<Employe> byId(@PathVariable int id) {
		return eserv.getById(id);
	}

//Update Part and  All field Updated
	@PutMapping("/update/{id}")
	public Employe updbyid(@RequestBody Employe up, @PathVariable int id) {
		return eserv.update(id, up);
	}
	
//Patch Update and Means Partial update selected field	
	@PatchMapping("/patch/{id}")
	public Employe patchbyid(@RequestBody Employe employe , @PathVariable int id) 
	{
		return eserv.patchUpadate(employe, id);
	};
	
}
