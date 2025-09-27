package com.example.LMSApp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import com.example.LMSApp.model.Book;
import com.example.LMSApp.model.TIssuebook;

@Repository
public interface Issuebookrepo extends JpaRepository<TIssuebook, Integer> {

	public List<TIssuebook> findByrollno(int rollno);

	public List<TIssuebook> findByBookid(int Bookid);

	



}
