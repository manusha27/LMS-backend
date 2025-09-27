package com.example.LMSApp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.LMSApp.model.Admin;
import com.example.LMSApp.service.Adminservice;

@RestController
@RequestMapping("/admin")
@CrossOrigin
public class Admincontroller {
	@Autowired
	private Adminservice adminservice;
	@PostMapping(value="/add/admin")
	public ResponseEntity<String> Addadmin(@RequestBody Admin admin){
		adminservice.addadmin(admin);
		return new ResponseEntity<String>("Admin added successfully",HttpStatus.CREATED);
	}
	@DeleteMapping(value="/delete/admin/{id}")
	public ResponseEntity<String> Deleteadmin(@PathVariable int id){
		adminservice.removeadmin(id);
		return new ResponseEntity<String>("Admin removed successfully",HttpStatus.OK);
	}

}
