package com.example.LMSApp.model;

import java.io.Serializable;

import java.sql.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.validation.constraints.NotNull;

import org.springframework.lang.NonNull;

import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity

public class TIssuebook implements Serializable{
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int Iid;
	private String Issueddate;
	private String Returndate;
	private int bookid;
	private int rollno;
  

public int getBookid() {
		return bookid;
	}

	public void setBookid(int bookid) {
		this.bookid = bookid;
	}

	public int getRollno() {
		return rollno;
	}

	public void setRollno(int rollno) {
		this.rollno = rollno;
	}

public TIssuebook(int iid, String issueddate, String returndate, int bookid, int rollno, String status) {
		super();
		Iid = iid;
		Issueddate = issueddate;
		Returndate = returndate;
		this.bookid = bookid;
		this.rollno = rollno;
		this.status = status;
	}

//	@JsonIgnore
//	@OneToOne(cascade = CascadeType.ALL,
//			fetch = FetchType.LAZY,
//			optional=false)
//	@JoinColumn(name = "Roll_no",
//	referencedColumnName = "rollno",
//	nullable = false)
//	private Student student;
	
	public TIssuebook() {
		super();
	}

	
	private String status;
	public int getIid() {
		return Iid;
	}
	
	public void setIid(int iid) {
		Iid = iid;
	}
	public String getIssueddate() {
		return Issueddate;
	}
	public void setIssueddate(String issueddate) {
		Issueddate = issueddate;
	}
	public String getReturndate() {
		return Returndate;
	}
	public void setReturndate(String returndate) {
		Returndate = returndate;
	}
//	public Student getStudent() {
//		return student;
//	}
//	public void setStudent(Student student) {
//		this.student = student;
//	}
		
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	

}
