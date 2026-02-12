package com.hcl.poc.sms.report.service;

import com.hcl.poc.sms.report.client.MarksClient;
import com.hcl.poc.sms.report.client.StudentClient;
import com.hcl.poc.sms.report.dto.Marks;
import com.hcl.poc.sms.report.dto.Student;
import com.hcl.poc.sms.report.exception.StudentNotFoundException;
import com.hcl.poc.sms.report.util.PdfUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GenerateReportService {
   @Autowired
   private StudentClient studentClient;

   @Autowired
   private MarksClient marksClient;

   public byte[] getStudentMarksReport(String rollNumber) {
      // Student student = new Student("Nagaraju", rollNumber, "10A");
      // Marks studentMarks = new Marks(80,80,80,80,80,480,"A");
      ResponseEntity<Student> studentResponse = null;
      ResponseEntity<Marks> marksResponse = null;

      studentResponse = studentClient.getStudentByRollNumber(Integer.parseInt(rollNumber));

      marksResponse = marksClient.getMarksByRollNo(rollNumber);

      return PdfUtil.createStudentProgressReport(studentResponse.getBody(),marksResponse.getBody());

   }

   public byte[] getClassWiseReport(String studentClass) {
      // Student student = new Student("Nagaraju", rollNumber, "10A");
      // Marks studentMarks = new Marks(80,80,80,80,80,480,"A");
      ResponseEntity<List<Student>> studentResponse = null;
      ResponseEntity<List<Marks>> marksResponse = null;
      try {
         studentResponse = studentClient.getStudentsByClass(studentClass);
      }catch (Exception e){
         throw new StudentNotFoundException("student record not available");
      }
      marksResponse = marksClient .getMarksByClass(studentClass);

      return PdfUtil.createClassWiseReport(studentResponse.getBody(),marksResponse.getBody());

   }
}
