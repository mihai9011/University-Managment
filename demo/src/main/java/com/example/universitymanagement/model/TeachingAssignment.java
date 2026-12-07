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
public class TeachingAssignment extends BaseEntity {
	@NotBlank(message = "Course ID is required")
	@Column(name = "course_id")
	private String courseId;
	@NotBlank(message = "Staff ID is required")
	@Column(name = "staff_id")
	private String staffId;
	@NotNull(message = "Managing type is required")
	@Enumerated(EnumType.STRING)
	private ManagingType managing;
	// read-only link over the same column, gives the foreign key in mysql
	@ManyToOne
	@JoinColumn(name = "course_id", insertable = false, updatable = false)
	private Course course;
	// read-only link over the same column, gives the foreign key in mysql
	@ManyToOne
	@JoinColumn(name = "staff_id", insertable = false, updatable = false)
	private Staff staff;

	public TeachingAssignment() {}

	public TeachingAssignment(String courseId, String staffId, ManagingType managing) {
		this.courseId = courseId;
		this.staffId = staffId;
		this.managing = managing;
	}

	public String getCourseId() { return courseId; }
	public void setCourseId(String courseId) { this.courseId = courseId; }
	public String getStaffId() { return staffId; }
	public void setStaffId(String staffId) { this.staffId = staffId; }
	public ManagingType getManaging() { return managing; }
	public void setManaging(ManagingType managing) { this.managing = managing; }
}
