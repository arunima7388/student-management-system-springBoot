package com.student.sms.service;

import com.student.sms.entity.Student;
import com.student.sms.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repository;
    public StudentService(StudentRepository repository) { this.repository = repository; }

    public List<Student> getAll() { return repository.findAll(); }
    public Student getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found"));
    }
    public Student save(Student student) {
        if (student.getJoiningDate() == null) student.setJoiningDate(java.time.LocalDate.now());
        if (student.getStatus() == null || student.getStatus().isBlank()) student.setStatus("ACTIVE");
        return repository.save(student);
    }
    public void delete(Long id) { repository.deleteById(id); }
    public List<Student> search(String keyword) {
        if (keyword == null || keyword.isBlank()) return getAll();
        return repository.findByNameContainingIgnoreCaseOrEmailContainingIgnoreCaseOrCourseContainingIgnoreCase(keyword, keyword, keyword);
    }
    public long count() { return repository.count(); }
    public long activeCount() { return repository.countByStatus("ACTIVE"); }
    public long inactiveCount() { return repository.countByStatus("INACTIVE"); }
    public long graduatedCount() { return repository.countByStatus("GRADUATED"); }
    public List<Student> recent() { return repository.findTop5ByOrderByJoiningDateDesc(); }
}
