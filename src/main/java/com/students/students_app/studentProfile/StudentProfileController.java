package com.students.students_app.studentProfile;

import com.fasterxml.jackson.annotation.JsonBackReference;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentProfileController {

    private final StudentProfileService profileService;


    public StudentProfileController(StudentProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping("/profile")

    public List<StudentProfileDTO> getAllProfiles() {

        return profileService.getAllProfiles();
    }

    @PostMapping("/profile")
    public StudentProfileDTO save(@RequestBody StudentProfile studentProfile) {

        return profileService.saveStudentProfile(studentProfile);
    }

}
