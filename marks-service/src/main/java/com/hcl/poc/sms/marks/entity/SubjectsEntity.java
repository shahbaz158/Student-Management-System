package com.hcl.poc.sms.marks.entity;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "subjects")
public class SubjectsEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String subject;
	private double mark;
	
	
	@Override
	public String toString() {
		return "SubjectsEntity [id=" + id + ", subject=" + subject + ", mark=" + mark + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(id, mark, subject);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		SubjectsEntity other = (SubjectsEntity) obj;
		return Objects.equals(id, other.id) && Double.doubleToLongBits(mark) == Double.doubleToLongBits(other.mark)
				&& Objects.equals(subject, other.subject);
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public double getMark() {
		return mark;
	}
	public void setMark(double mark) {
		this.mark = mark;
	}

}
