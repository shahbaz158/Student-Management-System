package com.hcl.poc.sms.marks.entity;

import java.util.List;
import java.util.Objects;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "marks")
public class MarksEntity {

	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private Long studentId;
	private String doj;
	private String grade;
	
	@OneToMany(cascade = CascadeType.ALL)
	private List<SubjectsEntity> subjects;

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

	@Override
	public int hashCode() {
		return Objects.hash(doj, grade, id, studentId, subjects);
	}
	public List<SubjectsEntity> getSubjects() {
		return subjects;
	}

	public void setSubjects(List<SubjectsEntity> subjects) {
		this.subjects = subjects;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		MarksEntity other = (MarksEntity) obj;
		return Objects.equals(doj, other.doj) && Objects.equals(grade, other.grade) && Objects.equals(id, other.id)
				&& Objects.equals(studentId, other.studentId) && Objects.equals(subjects, other.subjects);
	}

	@Override
	public String toString() {
		return "MarksEntity [id=" + id + ", studentId=" + studentId + ", doj=" + doj + ", grade=" + grade
				+ ", subjects=" + subjects + "]";
	}

}