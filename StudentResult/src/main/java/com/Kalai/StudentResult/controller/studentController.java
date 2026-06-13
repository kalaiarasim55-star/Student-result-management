package com.Kalai.StudentResult.controller;
import com.Kalai.StudentResult.model.Student;
import com.Kalai.StudentResult.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

    @RestController
    @RequestMapping("/api/students")
    public class studentController {

        @Autowired
        private StudentService studentService;

        // Add student
        @PostMapping("/add")
        public Student addStudent(
                @RequestBody Student student) {
            return studentService.addStudent(student);
        }

        // Get all students
        @GetMapping("/all")
        public List<Student> getAllStudents() {
            return studentService.getAllStudents();
        }

        // Get student by ID
        @GetMapping("/{id}")
        public Student getStudent(@PathVariable Long id) {
            return studentService.getStudentById(id);
        }

        // Delete student
        @DeleteMapping("/delete/{id}")
        public String deleteStudent(@PathVariable Long id) {
            studentService.deleteStudent(id);
            return "Student deleted successfully";
        }
    }


