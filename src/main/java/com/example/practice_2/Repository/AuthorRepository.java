package com.example.practice_2.Repository;

import com.example.practice_2.Entity.Author;
import com.example.practice_2.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Integer>{
}
