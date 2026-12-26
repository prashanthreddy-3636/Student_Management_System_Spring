
package com.training.student.repository;

import java.util.List;
import java.util.Optional;

import com.training.student.model.Student;

public interface StudentRepository {

    // Add a new student
    void save(Student student);

    // Retrieve all students
    List<Student> findAll();

    // Find student using ID
    Optional<Student> findById(int id);

    // Update existing student
    boolean update(Student student);

    // Delete student using ID
    boolean deleteById(int id);
}
