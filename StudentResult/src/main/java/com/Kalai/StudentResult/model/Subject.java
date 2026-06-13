package com.Kalai.StudentResult.model;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "subjects")

public class Subject {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String subjectName;

        private String subjectCode;

        private int semester;

        private String department;
    }

