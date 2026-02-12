package com.hcl.poc.sms.marks.dto;

import java.util.Objects;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class StudentDTO {

	private String name;
	private long rollNumber;
	private int studentClass;

	@Override
	public String toString() {
		return "StudentDTO [name=" + name + ", rollNumber=" + rollNumber + ", studentClass=" + studentClass + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(name, rollNumber, studentClass);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		StudentDTO other = (StudentDTO) obj;
		return Objects.equals(name, other.name) && rollNumber == other.rollNumber && studentClass == other.studentClass;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public long getRollNumber() {
		return rollNumber;
	}

	public void setRollNumber(long rollNumber) {
		this.rollNumber = rollNumber;
	}

	public int getStudentClass() {
		return studentClass;
	}

	public void setStudentClass(int studentClass) {
		this.studentClass = studentClass;
	}

}
