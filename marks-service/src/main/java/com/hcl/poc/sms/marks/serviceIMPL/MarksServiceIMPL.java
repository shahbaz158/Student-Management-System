package com.hcl.poc.sms.marks.serviceIMPL;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.hcl.poc.sms.marks.common.Urlconstant;
import com.hcl.poc.sms.marks.dto.MarksDTO;
import com.hcl.poc.sms.marks.dto.MarksRequestDTO;
import com.hcl.poc.sms.marks.dto.StudentDTO;
import com.hcl.poc.sms.marks.dto.SubjectsDTO;
import com.hcl.poc.sms.marks.entity.MarksEntity;
import com.hcl.poc.sms.marks.entity.SubjectsEntity;
import com.hcl.poc.sms.marks.repo.MarksRepo;
import com.hcl.poc.sms.marks.service.MarksService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

//import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
//import io.github.resilience4j.retry.annotation.Retry;

@Service
@EnableCaching
public class MarksServiceIMPL implements MarksService {

	@Autowired
	private MarksRepo marksRepo;

	@Autowired
	private RestTemplate restTemplate;
	// private static final Logger logger =
	// LoggerFactory.getLogger(MarksService.class);
	
//	 private final RestTemplate restTemplate;

//	 @Autowired
//	 public MarksServiceIMPL(RestTemplate restTemplate) {
//	        this.restTemplate = restTemplate;
//	    }
	

//	@Retry(name = "studentDetailsRetry", fallbackMethod = "fallbackStudentDetails")
	public List<StudentDTO> studentDetails(Long rollNumber) {
		String url = Urlconstant.STUDENT_URL+"/roll-number/"+rollNumber;
		ResponseEntity<StudentDTO> response = restTemplate.exchange(url, HttpMethod.GET, null,
				new ParameterizedTypeReference<StudentDTO>() {
				});
		if (response.getBody() != null) {
			return List.of(response.getBody());
		} else {
			throw new RuntimeException("Student not found with roll number: " + rollNumber);
		}
	}

	public MarksEntity fallbackStudentDetails(Exception e) {
		 System.out.println("Fallback triggered due to: " + e.getMessage());
		return new MarksEntity();
	}

	@Override
	@CircuitBreaker(name = "studentsService", fallbackMethod = "fallbackStudentDetails")
	public MarksEntity save(MarksRequestDTO requestDTO) {

		List<StudentDTO> studentDetails = studentDetails(requestDTO.getRollNumber());
		long rollNumber = requestDTO.getRollNumber();

		boolean rollNumberExists = studentDetails.stream()
				.anyMatch(student -> Long.valueOf(rollNumber).equals(student.getRollNumber()));

		if (!rollNumberExists) {
			throw new RuntimeException("Roll number " + rollNumber + " not found");
		}

		MarksEntity marksEntity = new MarksEntity();
		marksEntity.setDoj(requestDTO.getDoj());
		marksEntity.setStudentId(requestDTO.getRollNumber());

		List<SubjectsEntity> subjectsEntities = requestDTO.getSubjects().stream().map(subjectDTO -> {
			SubjectsEntity subjectsEntity = new SubjectsEntity();
			subjectsEntity.setSubject(subjectDTO.getSubject());
			subjectsEntity.setMark(subjectDTO.getMark());
			return subjectsEntity;
		}).collect(Collectors.toList());

		marksEntity.setSubjects(subjectsEntities);

		return marksRepo.save(marksEntity);
	}


	@Cacheable(cacheNames = "oneYearsCache", key = "#id")
	@Override
	public MarksDTO getById(Long id) {
		Optional<MarksEntity> data = marksRepo.findByStudentId(id);

		if (data.isPresent()) {
			MarksEntity marksEntity = data.get();
			double average = calculateAverage(marksEntity.getSubjects());
			String grade = calculateGrade(average);

			List<SubjectsDTO> subjectsDTOList = marksEntity.getSubjects().stream()
					.map(subject -> new SubjectsDTO(subject.getSubject(), subject.getMark()))
					.collect(Collectors.toList());
			MarksDTO marksDTO = new MarksDTO(marksEntity.getId(), marksEntity.getStudentId(), marksEntity.getDoj(),
					marksEntity.getGrade(), subjectsDTOList);
			marksDTO.setGrade(grade);

			return marksDTO;
		}

		return null;
	}

	@CachePut(value = "oneYearsCache", key = "#id")
	@Override
	public MarksEntity update(Long id, MarksRequestDTO requestDTO) {

		MarksEntity existingMarksEntity = marksRepo.findById(id)
				.orElseThrow(() -> new RuntimeException("Marks not found for studentId: " + id));

		List<SubjectsEntity> updatedSubjects = requestDTO.getSubjects().stream().map(subjectDTO -> {
			SubjectsEntity subjectsEntity = new SubjectsEntity();
			subjectsEntity.setSubject(subjectDTO.getSubject());
			subjectsEntity.setMark(subjectDTO.getMark());

			return subjectsEntity;
		}).collect(Collectors.toList());

		existingMarksEntity.setSubjects(updatedSubjects);

		MarksDTO data = getById(id);
		data.getGrade();
		existingMarksEntity.setGrade(data.getGrade());
		return marksRepo.save(existingMarksEntity);
	}

	private double calculateAverage(List<SubjectsEntity> subjects) {
		if (subjects == null || subjects.isEmpty()) {
			return 0;
		}

		double totalMarks = 0;
		for (SubjectsEntity subject : subjects) {
			totalMarks += subject.getMark();
		}

		return totalMarks / subjects.size();
	}

	private String calculateGrade(double average) {
		if (average >= 90)
			return "A+";
		if (average >= 80)
			return "A";
		if (average >= 70)
			return "B";
		if (average >= 60)
			return "C";
		if (average >= 50)
			return "D";
		return "F";
	}

}
