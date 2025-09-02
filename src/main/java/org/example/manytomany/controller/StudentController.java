package org.example.manytomany.controller;


import lombok.AllArgsConstructor;
import org.example.manytomany.entity.Course;
import org.example.manytomany.entity.Student;
import org.example.manytomany.repo.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")


public class StudentController {
    @Autowired
    private StudentRepository studentRepository;
    @PostMapping("")
    public ResponseEntity<Student> addStudent(@RequestBody Student student) {
        for (Course course : student.getCourses()) {
            course.getStudent().add(student); // ensure bidirectional link
        }
        return ResponseEntity.ok(studentRepository.save(student));
    }
}
