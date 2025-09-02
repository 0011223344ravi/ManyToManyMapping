package org.example.manytomany.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Getter
@Setter
@ToString
@Entity
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     private int id ;
     private String name ;
     @ManyToMany(mappedBy = "courses")
     private List<Student> student   = new ArrayList<>();
}
