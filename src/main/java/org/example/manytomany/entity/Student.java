package org.example.manytomany.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Getter
@Setter
@ToString
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id ;
    private String name ;
    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "student_course", // join table name
            joinColumns = @JoinColumn(name = "student_id"), // foreign key to student
            inverseJoinColumns = @JoinColumn(name = "course_id") // foreign key to course
    )
    private List<Course> courses = new ArrayList<>();
}
