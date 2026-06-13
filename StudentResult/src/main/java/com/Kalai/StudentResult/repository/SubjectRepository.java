package com.Kalai.StudentResult.repository;
import com.Kalai.StudentResult.model.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SubjectRepository extends JpaRepository<Subject, Long> {

        List<Subject> findByDepartment(String department);
    }

