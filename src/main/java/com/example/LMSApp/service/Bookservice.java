package com.example.LMSApp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.LMSApp.model.Book;
import com.example.LMSApp.repository.Bookrepo;

@Service
public class Bookservice {
	@Autowired
	private Bookrepo repo;
	public void insertbook(Book book) {
	repo.save(book);
	}
	public List<Book> viewallbooks() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}
	public void editbook(Book book) {
		// TODO Auto-generated method stub
		int id1=book.getBid();
		Book book1 = repo.getById(id1);
		repo.save(book1);
	}
	public void deletebook(int id) {
		// TODO Auto-generated method stub
		Book book2 = repo.getById(id);
		repo.delete(book2);
	}
	
	
	
}
