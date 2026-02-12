package com.hcl.poc.sms.student.controller;

import com.hcl.poc.sms.student.entity.Student;
import com.hcl.poc.sms.student.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // Add Student
    // POST mapping for creating a new student

    @PostMapping

    public ResponseEntity<Student> createStudent(@RequestBody Student student) {

        return new ResponseEntity<>(studentService.saveStudent(student), HttpStatus.CREATED);

    }



    // GET mapping for getting all students

    @GetMapping

    public ResponseEntity<List<Student>> getAllStudents() {

        return new ResponseEntity<>(studentService.getAllStudents(), HttpStatus.OK);

    }



    // GET mapping for getting a student by roll number

    @GetMapping("/roll-number/{rollNumber}")

    public ResponseEntity<Optional<Student>> getStudentByRollNumber(@PathVariable int rollNumber) {

        System.out.println("Requesting Student by Roll Number: " + rollNumber); // For debugging purposes



        Optional<Student> student = studentService.getStudentByRollNumber(rollNumber);



        if (student.isPresent()) {

            System.out.println("Student Found: " + student.get()); // For debugging purposes

            return new ResponseEntity<>(student, HttpStatus.OK);

        } else {

            System.out.println("Student Not Found"); // For debugging purposes

            return new ResponseEntity<>(HttpStatus.NOT_FOUND);

        }

    }



    // PUT mapping for updating a student by roll number

    @PutMapping("/roll-number/{rollNumber}")

    public ResponseEntity<Student> updateStudentByRollNumber(@PathVariable int rollNumber, @RequestBody Student updatedStudent) {

        return new ResponseEntity<>(studentService.updateStudentByRollNumber(rollNumber, updatedStudent), HttpStatus.OK);

    }



    // GET mapping for getting students by class

    @GetMapping("/class/{studentClass}")

    public ResponseEntity<List<Student>> getStudentsByClass(@PathVariable int studentClass) {

        return new ResponseEntity<>(studentService.getStudentsByClass(studentClass), HttpStatus.OK);

    }



    // DELETE mapping for deleting a student by roll number

    @DeleteMapping("/roll-number/{rollNumber}")

    public ResponseEntity<HttpStatus> deleteStudentByRollNumber(@PathVariable int rollNumber) {

        try {

            studentService.deleteStudentByRollNumber(rollNumber);

            return new ResponseEntity<>(HttpStatus.NO_CONTENT);

        } catch (RuntimeException e) {

            return new ResponseEntity<>(HttpStatus.NOT_FOUND);

        }

    }
}


