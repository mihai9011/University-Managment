package com.example.universitymanagement.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class Enrollment extends BaseEntity {
	@NotBlank(message = "Student ID is required")
	@Column(name = "student_id")
	private String studentId;
	@NotBlank(message = "Course ID is required")
	@Column(name = "course_id")
	private String courseId;
	@NotNull(message = "Grade is required")
	@Enumerated(EnumType.STRING)
	private Grade grade = Grade.NA;
	// read-only link over the same column, gives the foreign key in mysql
	@ManyToOne
	@JoinColumn(name = "student_id", insertable = false, updatable = false)
	private Student student;
	// read-only link over the same column, gives the foreign key in mysql
	@ManyToOne
	@JoinColumn(name = "course_id", insertable = false, updatable = false)
	private Course course;

	public Enrollment() {}

	public Enrollment(String studentId, String courseId) {
		this.studentId = studentId;
		this.courseId = courseId;
	}

	public String getStudentId() { return studentId; }
	public void setStudentId(String studentId) { this.studentId = studentId; }
	public String getCourseId() { return courseId; }
	public void setCourseId(String courseId) { this.courseId = courseId; }
	public Grade getGrade() { return grade; }
	public void setGrade(Grade grade) { this.grade = grade; }
}
