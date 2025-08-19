package com.students.students_app.school;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.students.students_app.students.Student;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class School {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    @OneToMany(
            mappedBy = "school"
    )
    @JsonManagedReference
    private List<Student> students;

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public School() {
    }
    public List<Student> getStudents() {
        return students;
    }



    public School(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
