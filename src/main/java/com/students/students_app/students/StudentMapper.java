package com.students.students_app.students;

import org.springframework.stereotype.Service;

@Service
public class StudentMapper {

    public StudentDTO toStudentDTO(Student student) {

        return new StudentDTO(student.getFirstName(),
                student.getLastName(),
                student.getEmail());
    }
    public StudentResponseDTO StudentResponseDTO(Student student) {

        return new StudentResponseDTO(student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getSchool().getId());
    }


}
