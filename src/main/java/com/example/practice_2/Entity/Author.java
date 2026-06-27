package com.example.practice_2.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table (name = "Author")
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    //author id
    private Integer id;

    //Getter and Setter for author Name
    private String name;

    //Getter and Setter for author contacts
    private Integer number;

    private String email;

    //Getter and Setter for author bio
    private String bio;

    //Default Constructor
       public Author() {
       }

       //Constructor
    public Author (Integer id, String name, Integer number, String email, String bio ){
           this.id = id;
           this.name = name;
           this.email = email;
           this.bio = bio;
    }
}
