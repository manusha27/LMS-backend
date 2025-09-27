package com.example.LMSApp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.LMSApp.model.Student;
import com.example.LMSApp.repository.Studentrepo;
@Service
public class Studentservice {
	@Autowired
	private Studentrepo srepo;

	public void addstudent(Student student) {
		// TODO Auto-generated method stub
		srepo.save(student);
	}

	public void removestudent(int id) {
		// TODO Auto-generated method stub
		Student student1= srepo.getById(id);
		srepo.delete(student1);
	}
	

}
