package com.hcl.poc.sms.report.client;

import com.hcl.poc.sms.report.dto.Student;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.ArrayList;
import java.util.List;

@FeignClient(name = "student-service", url = "http://localhost:8081", path = "/api/students")
public interface StudentClient {

    static final Logger log = LoggerFactory.getLogger(StudentClient.class);
    @GetMapping("/roll-number/{rollNumber}")
    @CircuitBreaker(name = "getStudentByRollNumberCircuitBreaker", fallbackMethod = "getStudentByRollNumberFallback")
    public ResponseEntity<Student> getStudentByRollNumber(@PathVariable("rollNumber") int rollNumber);


    default ResponseEntity<Student> getStudentByRollNumberFallback(Exception exception) {
        log.info("circuit breaker getStudentByRollNumberFallback method");

        Student student = new Student();
        ResponseEntity<Student> responseEntity = new ResponseEntity<>(student,HttpStatus.OK);
        return responseEntity;
    }

    @GetMapping("/class/{studentClass}")
    @CircuitBreaker(name = "getStudentsByClassCircuitBreaker", fallbackMethod = "getStudentsByClassFallback")
    public ResponseEntity<List<Student>> getStudentsByClass(@PathVariable("studentClass") String studentClass);

    default ResponseEntity<List<Student>> getStudentsByClassFallback(Exception exception) {
        log.info("circuit breaker getStudentsByClassFallback method");
        List<Student> list = new ArrayList<>();
        Student student = new Student();
        list.add(student);
        ResponseEntity<List<Student>> responseEntity = new ResponseEntity<>(list,HttpStatus.OK);
        return responseEntity;
    }
}
