package com.students.students_app.school;

import org.springframework.stereotype.Service;

@Service
public class SchoolMapper {
    public SchoolDto ToschoolDto(School school) {
        return new SchoolDto(school.getName());
    }

}
