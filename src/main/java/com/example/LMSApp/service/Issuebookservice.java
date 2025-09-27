package com.example.LMSApp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.example.LMSApp.model.TIssuebook;

import com.example.LMSApp.repository.Issuebookrepo;
//import com.example.LMSApp.repository.Issuedbooksrepo;

@Service
public class Issuebookservice {
	@Autowired
	private Issuebookrepo Irepo;


	public String bookissue(TIssuebook ibook) {
		// TODO Auto-generated method stub
		Irepo.save(ibook);
		return "issued";
	}
	public List<TIssuebook> getmyBox(int rollno) {
		// TODO Auto-generated method stub
		return Irepo.findByrollno( rollno);
	}


	public List<TIssuebook> getissues() {
		// TODO Auto-generated method stub
		return Irepo.findAll();
	}


	


	public List<TIssuebook> searchbybid(int Bookid) {
		// TODO Auto-generated method stub
		return Irepo.findByBookid( Bookid);
	}

	
}
