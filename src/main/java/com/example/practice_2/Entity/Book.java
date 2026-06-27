package com.example.practice_2.Entity;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "test")
public class Book {
    // Getter and Setter for ID
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Getter and Setter for Book Name
    private String title;

    // Getter and Setter for price
    private Integer price;

    // Getter and Setter for pages
    private Integer pages;

    //Getter and Setter for isbn
    private String isbn;

    // Default Constructor
    public Book() {
    }

    // Constructor
    public Book(Integer id, String title, Integer price, Integer pages, String isbn) {
        this.id = id;
        this.title = title;
        this.price = price;
        this.pages = pages;
        this.isbn = isbn;


    }


}
