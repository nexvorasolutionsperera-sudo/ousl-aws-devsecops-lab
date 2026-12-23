package lk.ac.ousl.studentapi.dto;

public record StudentRequest(
        String registrationNumber,
        String fullName,
        String degreeProgram
) {
}
