
package com.training.student.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.training.student.model.Student;
import com.training.student.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository repository;

    // Constructor Injection
    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    // Register Student
    public void registerStudent(Student student) {

        validateStudent(student);

        if (repository.findById(student.getId()).isPresent()) {
            throw new IllegalArgumentException(
                    "Student ID already exists: " + student.getId());
        }

        repository.save(student);

        System.out.println("Student registered successfully!");
    }

    // Display All Students
    public List<Student> getAllStudents() {

        return repository.findAll();
    }

    // Search Student
    public Optional<Student> searchStudent(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Student ID must be positive.");
        }

        return repository.findById(id);
    }

    // Update Student
    public boolean updateStudent(Student student) {

        validateStudent(student);

        boolean updated = repository.update(student);

        if (updated) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Student not found!");
        }

        return updated;
    }

    // Delete Student
    public boolean deleteStudent(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Student ID must be positive.");
        }

        boolean deleted = repository.deleteById(id);

        if (deleted) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found!");
        }

        return deleted;
    }

    // Student Validation
    private void validateStudent(Student student) {

        if (student == null) {
            throw new IllegalArgumentException(
                    "Student details cannot be null.");
        }

        if (student.getId() <= 0) {
            throw new IllegalArgumentException(
                    "Student ID must be positive.");
        }

        if (student.getFullName() == null
                || student.getFullName().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Student name cannot be empty.");
        }

        if (student.getEmail() == null
                || !student.getEmail().matches(
                        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException(
                    "Please enter a valid email.");
        }

        if (student.getCourse() == null
                || student.getCourse().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Course cannot be empty.");
        }

        if (student.getAge() < 16 || student.getAge() > 100) {
            throw new IllegalArgumentException(
                    "Age must be between 16 and 100.");
        }
    }
}
