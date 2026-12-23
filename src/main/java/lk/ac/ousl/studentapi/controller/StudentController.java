package lk.ac.ousl.studentapi.controller;

import lk.ac.ousl.studentapi.dto.StudentRequest;
import lk.ac.ousl.studentapi.dto.StudentResponse;
import lk.ac.ousl.studentapi.model.Student;
import lk.ac.ousl.studentapi.repository.StudentRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentRepository repository;

    public StudentController(StudentRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<StudentResponse> getAllStudents() {
        return repository.findAll()
                .stream()
                .map(StudentResponse::from)
                .toList();
    }

    @PostMapping
    public StudentResponse createStudent(
            @RequestBody StudentRequest request) {

        Student student = new Student();

        student.setRegistrationNumber(request.registrationNumber());
        student.setFullName(request.fullName());
        student.setDegreeProgram(request.degreeProgram());

        Student saved = repository.save(student);

        return StudentResponse.from(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> getStudentById(
            @PathVariable Long id) {

        return repository.findById(id)
                .map(StudentResponse::from)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentResponse> updateStudent(
            @PathVariable Long id,
            @RequestBody StudentRequest request) {

        return repository.findById(id)
                .map(existing -> {

                    existing.setRegistrationNumber(request.registrationNumber());
                    existing.setFullName(request.fullName());
                    existing.setDegreeProgram(request.degreeProgram());

                    Student saved = repository.save(existing);

                    return ResponseEntity.ok(StudentResponse.from(saved));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(
            @PathVariable Long id) {

        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}
