package com.example.universitymanagement.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Teacher extends Staff {
	private String title;
	@Column(name = "department_id")
	private String departmentId;
	// read-only link over the same column, gives the foreign key in mysql
	@ManyToOne
	@JoinColumn(name = "department_id", insertable = false, updatable = false)
	private Department department;
	private String email; // neue Eigenschaft (Aufgabe 5)
	private LocalDate hireDate; // neue Eigenschaft (Aufgabe 5)

	public Teacher() {}

	public Teacher(String name, String title, String departmentId, String email, LocalDate hireDate) {
		super(name);
		this.title = title;
		this.departmentId = departmentId;
		this.email = email;
		this.hireDate = hireDate;
	}

	public String getTitle() { return title; }
	public void setTitle(String title) { this.title = title; }
	public String getDepartmentId() { return departmentId; }
	public void setDepartmentId(String departmentId) { this.departmentId = departmentId; }
	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }
	public LocalDate getHireDate() { return hireDate; }
	public void setHireDate(LocalDate hireDate) { this.hireDate = hireDate; }
}
