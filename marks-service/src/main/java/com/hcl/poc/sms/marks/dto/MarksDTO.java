package com.hcl.poc.sms.marks.dto;

import java.util.List;

public class MarksDTO {

	private Long id;
	private Long studentId;
	private String doj;
	private String grade;
	private List<SubjectsDTO> subjects;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getStudentId() {
		return studentId;
	}

	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}

	public String getDoj() {
		return doj;
	}

	public void setDoj(String doj) {
		this.doj = doj;
	}

	public String getGrade() {
		return grade;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}

	public List<SubjectsDTO> getSubjectNames() {
		return subjects;
	}

	public void setSubjectNames(List<SubjectsDTO> subjectNames) {
		this.subjects = subjectNames;
	}

	public MarksDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public MarksDTO(Long id, Long studentId, String doj, String grade, List<SubjectsDTO> subjects) {
		super();
		this.id = id;
		this.studentId = studentId;
		this.doj = doj;
		this.grade = grade;
		this.subjects = subjects;
	}
}
