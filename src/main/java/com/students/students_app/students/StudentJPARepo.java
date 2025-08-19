package com.students.students_app.students;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentJPARepo extends JpaRepository<Student, Integer> {
    List<Student> findAllByFirstNameContaining(String firstName);

}
