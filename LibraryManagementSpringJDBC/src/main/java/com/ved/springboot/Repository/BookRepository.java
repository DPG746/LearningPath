package com.ved.springboot.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ved.springboot.model.Book;

public interface BookRepository extends JpaRepository<Book, Integer>{

	List<Book> findByCategory(String category);



}
