package com.Kalai.StudentResult.repository;
import com.Kalai.StudentResult.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

        Student findByEmail(String email);

        Student findByRollNumber(String rollNumber);
    }

