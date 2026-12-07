package com.example.universitymanagement.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class Department extends BaseEntity {
	@NotBlank(message = "Department name is required")
	@Size(max = 100, message = "Department name must be at most 100 characters")
	private String name;
	@NotBlank(message = "University ID is required")
	@Column(name = "university_id")
	private String universityId; // not in the uml, needed to keep University.departments in sync
	// read-only link over the same column, gives the foreign key in mysql
	@ManyToOne
	@JoinColumn(name = "university_id", insertable = false, updatable = false)
	private University university;
	@OneToMany(mappedBy = "department", fetch = FetchType.EAGER)
	@Fetch(FetchMode.SUBSELECT)
	private List<Course> courses = new ArrayList<>();
	@OneToMany(mappedBy = "department", fetch = FetchType.EAGER)
	@Fetch(FetchMode.SUBSELECT)
	private List<Teacher> teachers = new ArrayList<>();

	public Department() {}

	public Department(String name, String universityId) {
		this.name = name;
		this.universityId = universityId;
	}

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public String getUniversityId() { return universityId; }
	public void setUniversityId(String universityId) { this.universityId = universityId; }
	@JsonIgnore
	public List<Course> getCourses() { return courses; }
	public void setCourses(List<Course> courses) { this.courses = courses; }
	@JsonIgnore
	public List<Teacher> getTeachers() { return teachers; }
	public void setTeachers(List<Teacher> teachers) { this.teachers = teachers; }
}
