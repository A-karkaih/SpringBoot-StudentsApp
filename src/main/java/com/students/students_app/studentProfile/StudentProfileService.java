package com.students.students_app.studentProfile;

import com.students.students_app.students.StudentJPARepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentProfileService {
    private final ProfileMapper profileMapper;
    private final StudentProfileJPA repository;

    public StudentProfileService(ProfileMapper profileMapper, StudentProfileJPA repository) {
        this.profileMapper = profileMapper;
        this.repository = repository;
    }


    public List<StudentProfileDTO> getAllProfiles() {

        return repository.findAll().
                  stream().
                map(profileMapper::toStudentProfileDTO).
                collect(Collectors.toList());

    }

    public StudentProfileDTO saveStudentProfile(StudentProfile studentProfile) {

        return profileMapper.toStudentProfileDTO(repository.save(studentProfile));
    }


}
