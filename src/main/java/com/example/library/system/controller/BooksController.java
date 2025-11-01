package com.example.library.system.controller;

import com.example.library.system.model.books;
import com.example.library.system.services.booksServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class BooksController {

    private List<String> students = new ArrayList<>();

    public BooksController() {
        students.add("Nouran");
        students.add("Yasser");
        students.add("Mostafa");
    }

    @GetMapping("/Allstudents")
    public List<String> getStudents() {
        return students;
    }

    @GetMapping("/{i}")
    public String getStudentByIndex(@PathVariable int i) {

        return students.get(i);
    }

    @PostMapping("/add")
    public String addStudent(@RequestBody String name) {

        students.add(name);
        return "Student" + name;
    }

    @PutMapping("/{i}")
    public String updateStudent(@PathVariable int i, @RequestBody String newName) {


        students.set(i, newName);
        return "Student updated to " + newName;
    }

    @DeleteMapping("/{i}")
    public String deleteStudent(@PathVariable int i) {

        String removedStudent = students.remove(i);
        return "Removed student: " + removedStudent;
    }
}
