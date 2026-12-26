
package com.training.student;

import java.util.List;
import java.util.Optional;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.training.student.config.AppConfig;
import com.training.student.model.Student;
import com.training.student.service.StudentService;

public class Main {

    public static void main(String[] args) {

        // Start Spring Container
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        try {

            // Get StudentService Bean from Spring
            StudentService service =
                    context.getBean(StudentService.class);

            System.out.println("================================");
            System.out.println(" STUDENT MANAGEMENT SYSTEM");
            System.out.println("================================");

            // Register Students
            System.out.println("\n--- Register Students ---");

            service.registerStudent(
                    new Student(101, "Srikanth Pandula",
                            "srikanth@gmail.com", "Java Full Stack", 22));

            service.registerStudent(
                    new Student(102, "Prashanth Banda",
                            "prashanth@gmail.com", "Python Full Stack", 23));

            service.registerStudent(
                    new Student(103, "Mahesh Reddy",
                            "mahesh@gmail.com", "Angular", 22));

            // Display All Students
            System.out.println("\n--- All Students ---");

            List<Student> students = service.getAllStudents();

            for (Student student : students) {
                System.out.println(student);
            }

            // Search Student
            System.out.println("\n--- Search Student ---");

            Optional<Student> result = service.searchStudent(102);

            if (result.isPresent()) {
                System.out.println("Student Found: " + result.get());
            } else {
                System.out.println("Student not found!");
            }

            // Search Missing Student
            System.out.println("\n--- Search Missing Student ---");

            Optional<Student> missing = service.searchStudent(999);

            if (missing.isPresent()) {
                System.out.println(missing.get());
            } else {
                System.out.println("Student ID 999 not found!");
            }

            // Update Student
            System.out.println("\n--- Update Student ---");

            service.updateStudent(
                    new Student(102, "Prashanth Banda",
                            "prashanth@gmail.com", "Java Full Stack", 23));

            // Delete Student
            System.out.println("\n--- Delete Student ---");

            service.deleteStudent(103);
            
         // Invalid Input Testing
            System.out.println("\n--- Invalid Input Testing ---");

            try {
                service.registerStudent(
                        new Student(104, "", "invalid@gmail.com",
                                "Java", 21));
            } catch (IllegalArgumentException e) {
                System.out.println("Validation Error: " + e.getMessage());
            }

            try {
                service.registerStudent(
                        new Student(105, "karuna", "karuna@gmail.com",
                                "Java", 15));
            } catch (IllegalArgumentException e) {
                System.out.println("Validation Error: " + e.getMessage());
            }

            try {
                service.registerStudent(
                        new Student(106, "anitha", "invalid-email",
                                "Java", 22));
            } catch (IllegalArgumentException e) {
                System.out.println("Validation Error: " + e.getMessage());
            }
            
            // Display Final Student List
            System.out.println("\n--- Final Student List ---");

            for (Student student : service.getAllStudents()) {
                System.out.println(student);
            }

        } finally {

            // Close Spring Container
            context.close();

            System.out.println("\nSpring Container Closed.");
        }
    }
}
