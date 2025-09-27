package com.example.LMSApp.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.example.LMSApp.model.Book;
import com.example.LMSApp.service.Bookservice;

@RestController
@RequestMapping("/book")
@CrossOrigin
public class Bookcontroller {
	@Autowired
	private Bookservice bookservice;
	@PostMapping(value="/insert/book/details")
	public ResponseEntity<String> insertbook(@RequestBody Book book){
		bookservice.insertbook(book);
		return new ResponseEntity<String>("Inserted book succesfully",HttpStatus.CREATED);
	}
	@GetMapping(value="view/books")
	public ResponseEntity<List<Book>> viewbooks(){
		
		return new ResponseEntity<List<Book>>(bookservice.viewallbooks(),HttpStatus.OK);
	}
	@PutMapping(value="edit/book/details")
	public ResponseEntity<String> editbook(@RequestBody Book book){
		bookservice.editbook(book);
		return new ResponseEntity<String>("Updated successfully",HttpStatus.OK);
	}
	@DeleteMapping(value="delete/book/{id}")
	public ResponseEntity<String> deletebook(@PathVariable int id){
		bookservice.deletebook(id);
		return new ResponseEntity<String>("Deleted book",HttpStatus.OK);
	}

}
