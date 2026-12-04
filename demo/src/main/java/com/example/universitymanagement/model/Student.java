package com.example.universitymanagement.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;

@Entity
public class Student extends BaseEntity {
	private String name;
	private String email; // neue Eigenschaft (Aufgabe 5)
	private LocalDate birthDate; // neue Eigenschaft (Aufgabe 5)
	@OneToMany(mappedBy = "student", fetch = FetchType.EAGER)
	@Fetch(FetchMode.SUBSELECT)
	private List<Enrollment> enrollments = new ArrayList<>();

	public Student() {}

	public Student(String name, String email, LocalDate birthDate) {
		this.name = name;
		this.email = email;
		this.birthDate = birthDate;
	}

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }
	public LocalDate getBirthDate() { return birthDate; }
	public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
	@JsonIgnore
	public List<Enrollment> getEnrollments() { return enrollments; }
	public void setEnrollments(List<Enrollment> enrollments) { this.enrollments = enrollments; }
}
