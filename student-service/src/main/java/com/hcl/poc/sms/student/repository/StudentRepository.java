package com.hcl.poc.sms.student.repository;

import com.hcl.poc.sms.student.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Student findByRollNumber(int rollNumber);

    // Custom query to find students by class
    List<Student> findByStudentClass(int studentClass);
}