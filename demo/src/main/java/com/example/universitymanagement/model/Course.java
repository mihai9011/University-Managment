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
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Entity
public class Course extends BaseEntity {
	@NotBlank(message = "Title is required")
	@Size(min = 2, max = 100, message = "Title must be between 2 and 100 characters")
	private String title;
	@Positive(message = "Credits must be greater than 0")
	private int credits;
	@NotBlank(message = "Semester is required")
	@Size(max = 20, message = "Semester must be at most 20 characters")
	private String semester; // neue Eigenschaft (Aufgabe 5)
	@NotBlank(message = "Department ID is required")
	@Column(name = "department_id")
	private String departmentId;
	@NotBlank(message = "Room ID is required")
	@Column(name = "room_id")
	private String roomId;
	// read-only link over the same column, gives the foreign key in mysql
	@ManyToOne
	@JoinColumn(name = "department_id", insertable = false, updatable = false)
	private Department department;
	// read-only link over the same column, gives the foreign key in mysql
	@ManyToOne
	@JoinColumn(name = "room_id", insertable = false, updatable = false)
	private Room room;
	@OneToMany(mappedBy = "course", fetch = FetchType.EAGER)
	@Fetch(FetchMode.SUBSELECT)
	private List<Enrollment> enrollments = new ArrayList<>();
	@OneToMany(mappedBy = "course", fetch = FetchType.EAGER)
	@Fetch(FetchMode.SUBSELECT)
	private List<TeachingAssignment> assignments = new ArrayList<>();

	public Course() {}

	public Course(String title, int credits, String semester, String departmentId, String roomId) {
		this.title = title;
		this.credits = credits;
		this.semester = semester;
		this.departmentId = departmentId;
		this.roomId = roomId;
	}

	public String getTitle() { return title; }
	public void setTitle(String title) { this.title = title; }
	public int getCredits() { return credits; }
	public void setCredits(int credits) { this.credits = credits; }
	public String getSemester() { return semester; }
	public void setSemester(String semester) { this.semester = semester; }
	public String getDepartmentId() { return departmentId; }
	public void setDepartmentId(String departmentId) { this.departmentId = departmentId; }
	public String getRoomId() { return roomId; }
	public void setRoomId(String roomId) { this.roomId = roomId; }
	@JsonIgnore
	public List<Enrollment> getEnrollments() { return enrollments; }
	public void setEnrollments(List<Enrollment> enrollments) { this.enrollments = enrollments; }
	@JsonIgnore
	public List<TeachingAssignment> getAssignments() { return assignments; }
	public void setAssignments(List<TeachingAssignment> assignments) { this.assignments = assignments; }
}
