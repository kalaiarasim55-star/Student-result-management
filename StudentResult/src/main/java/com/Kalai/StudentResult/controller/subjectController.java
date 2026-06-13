package com.Kalai.StudentResult.controller;
import com.Kalai.StudentResult.model.Subject;
import com.Kalai.StudentResult.service.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

    @RestController
    @RequestMapping("/api/subjects")
    public class subjectController {

        @Autowired
        private SubjectService subjectService;

        // Add subject
        @PostMapping("/add")
        public Subject addSubject(
                @RequestBody Subject subject) {
            return subjectService.addSubject(subject);
        }

        // Get all subjects
        @GetMapping("/all")
        public List<Subject> getAllSubjects() {
            return subjectService.getAllSubjects();
        }

        // Get subject by ID
        @GetMapping("/{id}")
        public Subject getSubject(@PathVariable Long id) {
            return subjectService.getSubjectById(id);
        }

        // Delete subject
        @DeleteMapping("/delete/{id}")
        public String deleteSubject(@PathVariable Long id) {
            subjectService.deleteSubject(id);
            return "Subject deleted successfully";
        }
    }

