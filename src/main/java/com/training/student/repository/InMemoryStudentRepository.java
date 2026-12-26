
package com.training.student.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.training.student.model.Student;

@Repository
public class InMemoryStudentRepository implements StudentRepository {

    // In-memory student storage
    private final List<Student> students = new ArrayList<>();

    // Add student
    @Override
    public void save(Student student) {
        students.add(student);
    }

    // Get all students
    @Override
    public List<Student> findAll() {
        return new ArrayList<>(students);
    }

    // Find student by ID
    @Override
    public Optional<Student> findById(int id) {

        return students.stream()
                .filter(student -> student.getId() == id)
                .findFirst();
    }

    // Update student
    @Override
    public boolean update(Student updatedStudent) {

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).getId() == updatedStudent.getId()) {

                students.set(i, updatedStudent);
                return true;
            }
        }

        return false;
    }

    // Delete student
    @Override
    public boolean deleteById(int id) {

        return students.removeIf(student -> student.getId() == id);
    }
}
