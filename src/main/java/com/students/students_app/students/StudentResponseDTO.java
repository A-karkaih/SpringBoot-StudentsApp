package com.students.students_app.students;

import jakarta.validation.constraints.NotEmpty;

public record StudentResponseDTO(
        @NotEmpty
        String firstName,
        @NotEmpty
        String lastName,
        String email,
        Integer schoolId) {
}
