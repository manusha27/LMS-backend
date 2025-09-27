package com.example.LMSApp.model;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;
@Entity
@Table(name="Bookdetails")
public class Book implements Serializable{
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int Bid;
	private String Title;
	private String Author;
	private int isbn;
	
	public Book(int bid, String title, String author, int no_of_copies, int total, int isbn) {
		super();
		Bid = bid;
		Title = title;
		Author = author;
		this.isbn = isbn;
		
		
	}

	public Book() {
		super();
	}

	public int getBid() {
		return Bid;
	}
	
	public void setBid(int bid) {
		Bid = bid;
	}
	
	public String getTitle() {
		return Title;
	}
	
	public void setTitle(String title) {
		Title = title;
	}
	
	public String getAuthor() {
		return Author;
	}
	
	public void setAuthor(String author) {
		this.Author = author;
	}
	
	
	
	public int getIsbn() {
		return isbn;
	}

	public void setIsbn(int isbn) {
		this.isbn = isbn;
	}

	
	
}
