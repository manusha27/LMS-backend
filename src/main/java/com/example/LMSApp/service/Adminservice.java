package com.example.LMSApp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.LMSApp.model.Admin;
import com.example.LMSApp.model.Book;
import com.example.LMSApp.repository.Adminrepo;

@Service
public class Adminservice {
	@Autowired
	private Adminrepo arepo;

	public void addadmin(Admin admin) {
		// TODO Auto-generated method stub
		arepo.save(admin);
	}

	public void removeadmin(int id) {
		// TODO Auto-generated method stub
		Admin admin = arepo.getById(id);
		arepo.delete(admin);
	}

}
