package lk.ac.ousl.studentapi.controller;

import lk.ac.ousl.studentapi.dto.StudentRequest;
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
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    @PostMapping
    public Student createStudent(@RequestBody StudentRequest request) {
        Student student = new Student(
                request.registrationNumber(),
                request.fullName(),
                request.degreeProgram()
        );
        return repository.save(student);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable Long id,
            @RequestBody StudentRequest request) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setRegistrationNumber(request.registrationNumber());
                    existing.setFullName(request.fullName());
                    existing.setDegreeProgram(request.degreeProgram());
                    return ResponseEntity.ok(repository.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
