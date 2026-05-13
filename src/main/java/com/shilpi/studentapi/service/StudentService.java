package com.shilpi.studentapi.service;

import com.shilpi.studentapi.exception.StudentNotFoundException;
import com.shilpi.studentapi.model.Student;
import com.shilpi.studentapi.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class StudentService {

    private final StudentRepository studentRepository;

    // Get all students
    public List<Student> getAllStudents() {
        log.debug("Fetching all students");
        return studentRepository.findAll();
    }

    // Get student by ID
    public Student getStudentById(Long id) {
        log.debug("Fetching student with id: {}", id);
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    // Create new student
    public Student createStudent(Student student) {
        log.debug("Creating new student with email: {}", student.getEmail());

        // Check if email already exists
        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new IllegalArgumentException("A student with email " + student.getEmail() + " already exists");
        }

        Student saved = studentRepository.save(student);
        log.info("Student created successfully with id: {}", saved.getId());
        return saved;
    }

    // Update existing student
    public Student updateStudent(Long id, Student updatedStudent) {
        log.debug("Updating student with id: {}", id);

        Student existing = getStudentById(id);

        // Check if new email belongs to another student
        if (!existing.getEmail().equals(updatedStudent.getEmail())
                && studentRepository.existsByEmail(updatedStudent.getEmail())) {
            throw new IllegalArgumentException("Email " + updatedStudent.getEmail() + " is already in use");
        }

        existing.setFirstName(updatedStudent.getFirstName());
        existing.setLastName(updatedStudent.getLastName());
        existing.setEmail(updatedStudent.getEmail());
        existing.setCourse(updatedStudent.getCourse());
        existing.setYear(updatedStudent.getYear());
        existing.setGpa(updatedStudent.getGpa());

        Student updated = studentRepository.save(existing);
        log.info("Student updated successfully with id: {}", updated.getId());
        return updated;
    }

    // Delete student
    public void deleteStudent(Long id) {
        log.debug("Deleting student with id: {}", id);
        Student student = getStudentById(id);
        studentRepository.delete(student);
        log.info("Student deleted successfully with id: {}", id);
    }

    // Get students by course
    public List<Student> getStudentsByCourse(String course) {
        log.debug("Fetching students for course: {}", course);
        return studentRepository.findByCourse(course);
    }

    // Search students by name
    public List<Student> searchStudentsByName(String name) {
        log.debug("Searching students by name: {}", name);
        return studentRepository.searchByName(name);
    }

    // Get top students by GPA
    public List<Student> getTopStudents(Double minGpa) {
        log.debug("Fetching students with GPA >= {}", minGpa);
        return studentRepository.findStudentsWithMinGpa(minGpa);
    }
}
