package com.example.library.system.services;

import com.example.library.system.model.books;
import com.example.library.system.reposatory.booksReposatory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class booksServices {
    @Autowired
    private booksReposatory booksRepo;

    public List<books> retrieveBooks(){
        return booksRepo.findAll();

    }
public books addBook(books book){
        return booksRepo.save(book);
}
}
