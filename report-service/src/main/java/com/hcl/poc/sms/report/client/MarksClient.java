package com.hcl.poc.sms.report.client;

import com.hcl.poc.sms.report.dto.Marks;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.List;

@FeignClient(name = "marks-service", url = "http://localhost:8082", path = "/api/marks")
public interface MarksClient {
   static final Logger log = LoggerFactory.getLogger(MarksClient.class);
    @GetMapping("/{rollNo}")
    @CircuitBreaker(name = "getMarksByRollNoCircuitBreaker", fallbackMethod = "getMarksByRollNoFallback")
    public ResponseEntity<Marks> getMarksByRollNo(@PathVariable String rollNo);

    default ResponseEntity<Marks> getMarksByRollNoFallback(Exception exception) {
        log.info("circuit breaker getMarksByRollNoFallback method");
        Marks marks = new Marks();
        ResponseEntity<Marks> responseEntity = new ResponseEntity<>(marks,HttpStatus.OK);
        return responseEntity;
    }
    @GetMapping("/class/{studentClass}")
    @CircuitBreaker(name = "getMarksByClassCircuitBreaker", fallbackMethod = "getMarksByClassFallback")
    public ResponseEntity<List<Marks>> getMarksByClass(@PathVariable("studentClass") String studentClass);

    default ResponseEntity<List<Marks>> getMarksByClassFallback(Exception exception) {
        log.info("circuit breaker getMarksByClassFallback method");
        List<Marks> list = new ArrayList();
        Marks marks = new Marks();
        list.add(marks);
        ResponseEntity<List<Marks>> responseEntity = new ResponseEntity<List<Marks>>(list,HttpStatus.OK);
        return responseEntity;
    }

}
