package com.example.universitymanagement.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

@Entity
public class Teacher extends Staff {
	@NotBlank(message = "Title is required")
	@Size(min = 2, max = 50, message = "Title must be between 2 and 50 characters")
	private String title;
	@NotBlank(message = "Department ID is required")
	@Column(name = "department_id")
	private String departmentId;
	// read-only link over the same column, gives the foreign key in mysql
	@ManyToOne
	@JoinColumn(name = "department_id", insertable = false, updatable = false)
	private Department department;
	@NotBlank(message = "Email is required")
	@Email(message = "Invalid email format")
	private String email; // neue Eigenschaft (Aufgabe 5)
	@NotNull(message = "Hire date is required")
	@PastOrPresent(message = "Hire date cannot be in the future")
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
