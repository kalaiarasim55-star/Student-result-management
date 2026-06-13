package com.Kalai.StudentResult.model;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "students")
    public class Student {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String name;

        private String email;

        private String password;

        private String rollNumber;

        private String department;

        private int year;
    }

