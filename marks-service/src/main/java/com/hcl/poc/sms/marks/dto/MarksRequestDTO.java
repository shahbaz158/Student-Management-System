package com.hcl.poc.sms.marks.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class MarksRequestDTO {

	private Long rollNumber;
	private String doj;
	private List<SubjectsDTO> subjects;
	

	
	public Long getRollNumber() {
		return rollNumber;
	}

	public void setRollNumber(Long rollNumber) {
		this.rollNumber = rollNumber;
	}

	public String getDoj() {
		return doj;
	}

	public void setDoj(String doj) {
		this.doj = doj;
	}

	
	public List<SubjectsDTO> getSubjects() {
		return subjects;
	}

	public void setSubjects(List<SubjectsDTO> subjects) {
		this.subjects = subjects;
	}

}
