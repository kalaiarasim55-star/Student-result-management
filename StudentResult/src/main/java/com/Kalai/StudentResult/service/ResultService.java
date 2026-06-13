package com.Kalai.StudentResult.service;
import com.Kalai.StudentResult.model.Result;
import com.Kalai.StudentResult.repository.ResultRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

    @Service
    public class ResultService {

        @Autowired
        private ResultRepository resultRepository;

        // Add result with auto grade calculation
        public Result addResult(Result result) {
            result.setGrade(calculateGrade(
                    result.getMarksObtained(),
                    result.getTotalMarks()));
            result.setStatus(calculateStatus(
                    result.getMarksObtained(),
                    result.getTotalMarks()));
            return resultRepository.save(result);
        }

        // Get all results for a student
        public List<Result> getResultsByStudent(Long studentId) {
            return resultRepository
                    .findByStudentId(studentId);
        }

        // Get results by student and semester
        public List<Result> getResultsBySemester(Long studentId, int semester) {
            return resultRepository
                    .findByStudentIdAndSemester(studentId, semester);
        }

        // Auto calculate grade
        private String calculateGrade(int marks, int total) {
            double percentage = (marks * 100.0) / total;
            if (percentage >= 90) return "A+";
            else if (percentage >= 80) return "A";
            else if (percentage >= 70) return "B";
            else if (percentage >= 60) return "C";
            else if (percentage >= 50) return "D";
            else return "F";
        }

        // Auto calculate pass/fail
        private String calculateStatus(int marks, int total) {
            double percentage = (marks * 100.0) / total;
            return percentage >= 50 ? "Pass" : "Fail";
        }
    }

