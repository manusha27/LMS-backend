package com.example.LMSApp.model;

import java.io.Serializable;
import java.sql.Date;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="Admindetails")
public class Admin implements Serializable {
	private static final long serialVersionUID = 1L;
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int Adminid;
private String firstname;
private String Lastname;
private String DOB;
private String Gender;
private String emailid;
private String phoneno;
public Admin() {
	super();
}
public Admin(int adminid, String firstname, String lastname, String dOB, String gender, String emailid, String phoneno) {
	super();
	Adminid = adminid;
	this.firstname = firstname;
	Lastname = lastname;
	DOB = dOB;
	Gender = gender;
	this.emailid = emailid;
	this.phoneno = phoneno;
}
public int getAdminid() {
	return Adminid;
}
public void setAdminid(int adminid) {
	Adminid = adminid;
}
public String getFirstname() {
	return firstname;
}
public void setFirstname(String firstname) {
	this.firstname = firstname;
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
