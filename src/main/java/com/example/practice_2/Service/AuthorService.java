package com.example.practice_2.Service;

import com.example.practice_2.Entity.Author;
import com.example.practice_2.Repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;

    @Autowired
    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    public List<Author> getAllAuthors() {
        return authorRepository.findAll();  // .findAll() not = findAll()
    }

    public Author getAuthorById(Integer id) {
        Optional<Author> author = authorRepository.findById(id);
        return author.orElse(null);
    }

    public Author addAuthor(Author author) {
        return authorRepository.save(author);
    }

    public Author updateAuthor(Integer id, Author authorDetails) {
        Author author = getAuthorById(id);
        if (author != null) {
            author.setName(authorDetails.getName());
            author.setEmail(authorDetails.getEmail());
            author.setNumber(authorDetails.getNumber());
            author.setBio(authorDetails.getBio());
            return authorRepository.save(author);
        }
        return null;
    }

    public void deleteAuthor(Integer id) {
        authorRepository.deleteById(id);
    }
}