package com.hcl.poc.sms.report.controller;

import com.hcl.poc.sms.report.service.GenerateReportService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
public class GenerateReportsController {
    @Autowired
    private GenerateReportService generateReportService;



    @Autowired
    private HttpServletResponse response;

    public GenerateReportsController(GenerateReportService generateReportService, HttpServletResponse response) {
        this.generateReportService = generateReportService;
        this.response = response;
    }

    @GetMapping("/student-report/{rollNumber}")
    public ResponseEntity<byte[]> getStudentMarksReport(@PathVariable("rollNumber") String rollNumber){

        byte[] byteArray = generateReportService.getStudentMarksReport(rollNumber);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        String filename = "student-progress-report.pdf";
        headers.setContentDispositionFormData(filename, filename);
        headers.setCacheControl("must-revalidate, post-check=0, pre-check=0");
        ResponseEntity<byte[]> response = new ResponseEntity<>(byteArray, headers, HttpStatus.OK);
        return response;
    }

    @GetMapping("/class-report/{classId}")
    public ResponseEntity<byte[]> getClassWiseReport(@PathVariable("classId") String studentClass){

        byte[] contents = generateReportService.getClassWiseReport(studentClass);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        // Here you have to set the actual filename of your pdf
        String filename = "class-wise-report.pdf";
        headers.setContentDispositionFormData(filename, filename);
        headers.setCacheControl("must-revalidate, post-check=0, pre-check=0");
        ResponseEntity<byte[]> response = new ResponseEntity<>(contents, headers, HttpStatus.OK);
        return response;
    }

}
