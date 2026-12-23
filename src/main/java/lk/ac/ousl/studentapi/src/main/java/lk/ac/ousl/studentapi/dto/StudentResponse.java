package lk.ac.ousl.studentapi.dto;

import lk.ac.ousl.studentapi.model.Student;

public record StudentResponse(
        Long id,
        String registrationNumber,
        String fullName,
        String degreeProgram
) {

    public static StudentResponse from(Student student) {
        return new StudentResponse(
                student.getId(),
                student.getRegistrationNumber(),
                student.getFullName(),
                student.getDegreeProgram()
        );
    }
}
