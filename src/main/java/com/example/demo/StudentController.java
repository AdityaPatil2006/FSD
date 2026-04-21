package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin
public class StudentController {

    private final StudentRepository repo;

    public StudentController(StudentRepository repo) {
        this.repo = repo;
    }

    @PostMapping("/register")
    public Student register(@RequestBody Student s) {
        return repo.save(s);
    }

    @GetMapping("/register")
    public List<Student> getAll() {
        return repo.findAll();
    }

    // ✅ DELETE API (must be present)
    @DeleteMapping("/delete/{id}")
    public void deleteStudent(@PathVariable Long id) {
        repo.deleteById(id);
    }
}