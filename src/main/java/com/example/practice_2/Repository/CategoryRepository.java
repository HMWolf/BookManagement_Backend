package com.example.practice_2.Repository;

import com.example.practice_2.Entity.Book;
import com.example.practice_2.Entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer>{
}
