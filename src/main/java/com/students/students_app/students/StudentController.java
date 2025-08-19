package com.students.students_app.students;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@RestController
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }


    @PostMapping("/students")
    public StudentDTO saveStudent(@Valid @RequestBody Student student) {

        return studentService.saveStudent(student);
    }


    @GetMapping("/students")
    public List<StudentDTO> getAllStudents() {

        return studentService.getAllStudents();
    }

    @GetMapping("/students/{student-id}")
    public StudentDTO getStudentByID(@PathVariable("student-id") Integer id) {
        return studentService.getStudentByID(id);

    }

    @GetMapping("/students/search/{student-name}")
    public List<StudentDTO> findStudentsByName(@PathVariable("student-name") String name) {
        return studentService.findStudentsByName(name);

    }

    @DeleteMapping("/students/{student-id}")
    @ResponseStatus(HttpStatus.OK)
    public void delete(@PathVariable("student-id") int id) {
        studentService.delete(id);
    }

    @DeleteMapping("/students/delete-all")
    @Transactional
    public String deleteAll() {

        return studentService.deleteAll();
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleMethodArgumentValidation(
            MethodArgumentNotValidException exp
    ) {
        var errors = new HashMap<String, String>();
        exp.getBindingResult().getAllErrors().
                forEach(error -> {
                    var fieldName = ((FieldError) error).getField();
                    var errorMessage = error.getDefaultMessage();
                    errors.put(fieldName, errorMessage);
                });
        return new ResponseEntity<>(errors.values(), HttpStatus.BAD_REQUEST);
    }

}
