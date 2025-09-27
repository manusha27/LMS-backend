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

import com.example.LMSApp.model.Student;
import com.example.LMSApp.service.Studentservice;
@RestController
@RequestMapping("/student")
@CrossOrigin
public class Studentcontroller {
	@Autowired
	private Studentservice studentservice;
	@PostMapping(value = "/add/student")
	public ResponseEntity<String> Addstudent(@RequestBody Student student){
		studentservice.addstudent(student);
		return new ResponseEntity<String>("Student record added successfully",HttpStatus.CREATED);
	}
	@DeleteMapping(value="/remove/student/{id}")
	public ResponseEntity<String> Removestudent(@PathVariable int id){
		studentservice.removestudent(id);
		return new ResponseEntity<String>("Student record removed successfully",HttpStatus.OK);
	}
}
