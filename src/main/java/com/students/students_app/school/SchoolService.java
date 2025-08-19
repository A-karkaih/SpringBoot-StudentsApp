package com.students.students_app.school;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SchoolService {
    private final SchoolMapper schoolMapper;
    private final SchoolRepo repository;

    public SchoolService(SchoolMapper schoolMapper, SchoolRepo repository) {
        this.schoolMapper = schoolMapper;
        this.repository = repository;
    }

    public SchoolDto create(@RequestBody School school) {

        return schoolMapper.ToschoolDto(repository.save(school));
    }



    public List<SchoolDto> findAllSchools() {
        return repository.findAll().stream().
                map(schoolMapper::ToschoolDto).
                collect(Collectors.toList());
    }

}
