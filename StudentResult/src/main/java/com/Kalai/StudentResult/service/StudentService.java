package com.Kalai.StudentResult.service;
import com.Kalai.StudentResult.model.Student;
import com.Kalai.StudentResult.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;


    @Service
    public class StudentService {

        @Autowired
        private StudentRepository StudentRepository;

        // Get all students
        public List<Student> getAllStudents() {
            return StudentRepository.findAll();
        }

        // Add new student
        public Student addStudent(Student student) {
            return StudentRepository.save(student);
        }

        // Get student by ID
        public Student getStudentById(Long id) {
            return StudentRepository.findById(id)
                    .orElse(null);
        }

        // Get student by roll number
        public Student getByRollNumber(String rollNumber) {
            return StudentRepository
                    .findByRollNumber(rollNumber);
        }

        // Delete student
        public void deleteStudent(Long id) {
            StudentRepository.deleteById(id);
        }
    }

