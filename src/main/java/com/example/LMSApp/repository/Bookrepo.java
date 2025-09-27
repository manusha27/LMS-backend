package com.example.LMSApp.repository;

import java.util.List;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.LMSApp.model.Book;
@Repository
public interface Bookrepo extends JpaRepository<Book, Integer> {

}
