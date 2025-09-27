package com.example.LMSApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.LMSApp.model.Admin;
@Repository
public interface Adminrepo extends JpaRepository<Admin, Integer> {

}
