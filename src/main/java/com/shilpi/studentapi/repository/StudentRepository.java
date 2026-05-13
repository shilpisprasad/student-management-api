package com.shilpi.studentapi.repository;

import com.shilpi.studentapi.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Find student by email
    Optional<Student> findByEmail(String email);

    // Find all students in a course
    List<Student> findByCourse(String course);

    // Find students by year
    List<Student> findByYear(Integer year);

    // Search students by name (case insensitive)
    @Query("SELECT s FROM Student s WHERE LOWER(s.firstName) LIKE LOWER(CONCAT('%', :name, '%')) OR LOWER(s.lastName) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Student> searchByName(String name);

    // Find top students by GPA
    @Query("SELECT s FROM Student s WHERE s.gpa >= :minGpa ORDER BY s.gpa DESC")
    List<Student> findStudentsWithMinGpa(Double minGpa);

    // Check if email already exists
    boolean existsByEmail(String email);
}
