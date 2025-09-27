package com.example.LMSApp.model;

import java.io.Serializable;

import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name = "Studentdetails")
public class Student implements Serializable {
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int Rollno;
//	@OneToOne(mappedBy = "student")
//	private TIssuebook tIssuebook;
	
	private String Firstname;
	private String Lastname;
	private String DOB;
	private String Gender;
	private String emailid;
	private String phoneno;
	public Student(int rollno, String firstname, String lastname, String dOB, String gender,
			String emailid, String phoneno) {
		super();
		this.Rollno=rollno;
		//this.tIssuebook = tIssuebook;
		Firstname = firstname;
		Lastname = lastname;
		DOB = dOB;
		Gender = gender;
		this.emailid = emailid;
		this.phoneno = phoneno;
	}

public Student() {
		super();
	}

public void setRollno(int rollno) {
	Rollno = rollno;
}
public int getRollno() {
	return Rollno;
}
public String getFirstname() {
	return Firstname;
}

public void setFirstname(String firstname) {
	Firstname = firstname;
}
public String getLastname() {
	return Lastname;
}

public void setLastname(String lastname) {
	Lastname = lastname;
}
public String getDOB() {
	return DOB;
}

public void setDOB(String dOB) {
	DOB = dOB;
}
public String getGender() {
	return Gender;
}

public void setGender(String gender) {
	Gender = gender;
}
public String getEmailid() {
	return emailid;
}

public void setEmailid(String emailid) {
	this.emailid = emailid;
}
public String getPhoneno() {
	return phoneno;
}

public void setPhoneno(String phoneno) {
	this.phoneno = phoneno;
}

}
