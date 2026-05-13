package com.shilpi.studentapi.controller;

import com.shilpi.studentapi.model.Student;
import com.shilpi.studentapi.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
@Slf4j
public class StudentController {

    private final StudentService studentService;

    // GET /api/students — get all students
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        log.info("GET /api/students");
        List<Student> students = studentService.getAllStudents();
        return ResponseEntity.ok(students);
    }

    // GET /api/students/{id} — get student by ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        log.info("GET /api/students/{}", id);
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    // POST /api/students — create new student
    @PostMapping
    public ResponseEntity<Student> createStudent(@Valid @RequestBody Student student) {
        log.info("POST /api/students");
        Student created = studentService.createStudent(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // PUT /api/students/{id} — update existing student
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody Student student) {
        log.info("PUT /api/students/{}", id);
        return ResponseEntity.ok(studentService.updateStudent(id, student));
    }

    // DELETE /api/students/{id} — delete student
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        log.info("DELETE /api/students/{}", id);
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    // GET /api/students/course/{course} — filter by course
    @GetMapping("/course/{course}")
    public ResponseEntity<List<Student>> getStudentsByCourse(@PathVariable String course) {
        log.info("GET /api/students/course/{}", course);
        return ResponseEntity.ok(studentService.getStudentsByCourse(course));
    }

    // GET /api/students/search?name=xyz — search by name
    @GetMapping("/search")
    public ResponseEntity<List<Student>> searchStudents(@RequestParam String name) {
        log.info("GET /api/students/search?name={}", name);
        return ResponseEntity.ok(studentService.searchStudentsByName(name));
    }

    // GET /api/students/toppers?minGpa=8.0 — get top students
    @GetMapping("/toppers")
    public ResponseEntity<List<Student>> getTopStudents(
            @RequestParam(defaultValue = "8.0") Double minGpa) {
        log.info("GET /api/students/toppers?minGpa={}", minGpa);
        return ResponseEntity.ok(studentService.getTopStudents(minGpa));
    }
}
