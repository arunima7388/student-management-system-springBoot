package com.student.sms.repository;

import com.student.sms.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByNameContainingIgnoreCaseOrEmailContainingIgnoreCaseOrCourseContainingIgnoreCase(
            String name, String email, String course);
    long countByStatus(String status);
    List<Student> findTop5ByOrderByJoiningDateDesc();
}
