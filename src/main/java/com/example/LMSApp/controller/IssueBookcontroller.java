package com.example.LMSApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.LMSApp.model.TIssuebook;
//import com.example.LMSApp.model.IssuedBooks;
import com.example.LMSApp.service.Issuebookservice;


@RestController
@RequestMapping("/issue")
@CrossOrigin(origins = "http://localhost:4200")
public class IssueBookcontroller {
	@Autowired
	private Issuebookservice Iservice;
	@PostMapping(value = "/issue/book")
	public ResponseEntity<String> issuebook(@RequestBody TIssuebook ibook){
		String Status = Iservice.bookissue(ibook);
		
		return new ResponseEntity<String>(Status ,HttpStatus.CREATED);
}
	@GetMapping(value = "/get/my/box/{rollno}")
	public ResponseEntity<List<TIssuebook>> viewbooks(@PathVariable int rollno){
		
		return new ResponseEntity<List<TIssuebook>>(Iservice.getmyBox(rollno),HttpStatus.OK);
	}
	@GetMapping(value = "/get/all/issues")
	public ResponseEntity<List<TIssuebook>> viewissues(){
		
		return new ResponseEntity<List<TIssuebook>>(Iservice.getissues(),HttpStatus.OK);
	}
	@GetMapping(value = "/get/all/issues/{Bookid}")
	public ResponseEntity<List<TIssuebook>> searchbybook(@PathVariable int Bookid){
		
		return new ResponseEntity<List<TIssuebook>>(Iservice.searchbybid(Bookid),HttpStatus.OK);
	}
	
	

}

