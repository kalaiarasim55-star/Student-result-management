package com.Kalai.StudentResult.controller;
import com.Kalai.StudentResult.model.Result;
import com.Kalai.StudentResult.service.ResultService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

    @RestController
    @RequestMapping("/api/results")
    public class resultController {

        @Autowired
        private ResultService resultService;

        // Add result
        @PostMapping("/add")
        public Result addResult(
                @RequestBody Result result) {
            return resultService.addResult(result);
        }

        // Get all results for a student
        @GetMapping("/student/{studentId}")
        public List<Result> getStudentResults(
                @PathVariable Long studentId) {
            return resultService
                    .getResultsByStudent(studentId);
        }

        // Get results by semester
        @GetMapping("/student/{studentId}/semester/{semester}")
        public List<Result> getResultsBySemester(
                @PathVariable Long studentId,
                @PathVariable int semester) {
            return resultService
                    .getResultsBySemester(studentId, semester);
        }
    }

