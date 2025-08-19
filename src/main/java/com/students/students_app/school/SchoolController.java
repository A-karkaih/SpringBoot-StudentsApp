package com.students.students_app.school;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class SchoolController {


  private final SchoolService schoolService ;

    public SchoolController(SchoolService schoolService) {
        this.schoolService = schoolService;
    }

    @PostMapping("/schools")
    private SchoolDto create(@RequestBody School school) {

        return schoolService.create(school);
    }



    @GetMapping("/schools")
    private List<SchoolDto> findAllSchools() {
        return schoolService.findAllSchools();
    }


}
