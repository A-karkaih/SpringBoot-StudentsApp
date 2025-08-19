package com.students.students_app.studentProfile;

import org.springframework.stereotype.Service;

@Service
public class ProfileMapper {

    public StudentProfileDTO toStudentProfileDTO(StudentProfile studentProfile){

        return new StudentProfileDTO(studentProfile.getBio());
    }

}
