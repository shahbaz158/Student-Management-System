package com.hcl.poc.sms.student.service;

import com.hcl.poc.sms.student.repository.StudentRepository;
import com.hcl.poc.sms.student.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {

        this.studentRepository = studentRepository;

    }



    // Method to save a new student

    public Student saveStudent(Student student) {

        return studentRepository.save(student);

    }



    // Method to get all students

    public List<Student> getAllStudents() {

        return studentRepository.findAll();

    }



    // Method to get a student by roll number

    public Optional<Student> getStudentByRollNumber(int rollNumber) {
        Student student = studentRepository.findByRollNumber(rollNumber);
        System.out.println("Found Student: " + student); // For debugging purposes
        return Optional.ofNullable(student);
    }



    // Method to update a student by roll number

    public Student updateStudentByRollNumber(int rollNumber, Student updatedStudent) {

        Optional<Student> existingStudent = getStudentByRollNumber(rollNumber);



        if (existingStudent.isPresent()) {

            existingStudent.get().setName(updatedStudent.getName());

            existingStudent.get().setStudentClass(updatedStudent.getStudentClass());

            return saveStudent(existingStudent.get());

        } else {

            throw new RuntimeException("Student not found with roll number: " + rollNumber);

        }

    }



    // Method to get students by class

    public List<Student> getStudentsByClass(int studentClass) {

        return studentRepository.findByStudentClass(studentClass);

    }



    // Method to delete a student by roll number

    public void deleteStudentByRollNumber(int rollNumber) {

        Optional<Student> existingStudent = getStudentByRollNumber(rollNumber);



        if (existingStudent.isPresent()) {

            studentRepository.delete(existingStudent.get());

        } else {

            throw new RuntimeException("Student not found with roll number: " + rollNumber);

        }

    }
}