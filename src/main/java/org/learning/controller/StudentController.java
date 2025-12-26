package org.learning.controller;

import org.learning.model.Student;
import org.learning.repository.StudentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    public StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    @GetMapping("/")
    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }

    @GetMapping("/{course}")
    public Student getUserByCourse(@PathVariable String course){
        return studentRepository.findByCourse(course).orElse(null);
    }

    @PostMapping("/")
    public Student saveStudent(@RequestBody Student student){
        return studentRepository.save(student);
    }
}
