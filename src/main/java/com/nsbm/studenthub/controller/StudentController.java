package com.nsbm.studenthub.controller;

import com.nsbm.studenthub.model.Student;
import com.nsbm.studenthub.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService service;

    @PostMapping
    public Student create(@RequestBody Student student) {
        return service.save(student);
    }

    @GetMapping
    public Page<Student> getAll(
            @RequestParam int page,
            @RequestParam int size
    ) {
        return service.getAll(PageRequest.of(page, size));
    }

    @GetMapping("/{id}")
    public Student getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/sorted")
    public Page<Student> getSorted(
            @RequestParam int page,
            @RequestParam int size
    ) {
        return service.getAll(PageRequest.of(page, size).withSort(
                org.springframework.data.domain.Sort.by("name")
        ));
    }
}
