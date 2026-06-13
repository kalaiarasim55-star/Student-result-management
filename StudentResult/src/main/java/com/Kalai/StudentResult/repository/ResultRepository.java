package com.Kalai.StudentResult.repository;

import com.Kalai.StudentResult.model.Result;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;


public interface ResultRepository extends JpaRepository<Result, Long> {
    @Query("SELECT r FROM Result r " +
            "JOIN FETCH r.student " +
            "JOIN FETCH r.subject " +
            "WHERE r.student.id = :studentId")
    List<Result> findByStudentId(Long studentId);

    @Query("SELECT r FROM Result r " +
            "JOIN FETCH r.student " +
            "JOIN FETCH r.subject " +
            "WHERE r.student.id = :studentId " +
            "AND r.semester = :semester")
    List<Result> findByStudentIdAndSemester(
            Long studentId, int semester);
}


