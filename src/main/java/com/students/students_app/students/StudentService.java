package com.students.students_app.students;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {
    @PersistenceContext
    private EntityManager entityManager;
    private final StudentJPARepo repository;
    private final StudentMapper studentMapper;

    public StudentService(StudentJPARepo repository, StudentMapper studentMapper) {
        this.repository = repository;
        this.studentMapper = studentMapper;
    }
    //Save Students

    public StudentDTO saveStudent(Student student) {
        return studentMapper.toStudentDTO(repository.save(student));

    }

    //Get All Students
    public List<StudentDTO> getAllStudents() {

        return repository.findAll().stream()
                .map(studentMapper::toStudentDTO).
                collect(Collectors.toList());
    }

    //Get Student By ID
    public StudentDTO getStudentByID(Integer id) {
        return repository.findById(id).
                map(studentMapper::toStudentDTO)
                .orElse(null);

    }

    //Get Student By Name
    @GetMapping("/students/search/{student-name}")
    public List<StudentDTO> findStudentsByName(@PathVariable("student-name") String name) {
        return repository.findAllByFirstNameContaining(name).
                stream().
                map(studentMapper::toStudentDTO)
                .collect(Collectors.toList());

    }

    //Delete Student By ID
    @DeleteMapping("/students/{student-id}")
    @ResponseStatus(HttpStatus.OK)
    public void delete(@PathVariable("student-id") int id) {
        repository.deleteById(id);
    }

    //Deletes Students
    @DeleteMapping("/students/delete-all")
    @Transactional
    public String deleteAll() {
        long count = repository.count(); // how many records exist

        if (count == 0) {
            return "No students to delete";
        }

        repository.deleteAll();
        entityManager.createNativeQuery("ALTER SEQUENCE students_id_seq RESTART WITH 1").executeUpdate();
        return "Database cleared";
    }


}
