package com.example.universitymanagement.model;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import com.fasterxml.jackson.annotation.JsonIgnore;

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
public class Room extends BaseEntity {
	@Positive(message = "Capacity must be greater than 0")
	private double capacity;
	@NotBlank(message = "Room number is required")
	@Size(max = 50, message = "Room number must be at most 50 characters")
	private String number;
	@NotBlank(message = "University ID is required")
	@Column(name = "university_id")
	private String universityId; // not in the uml, needed to keep University.rooms in sync
	// read-only link over the same column, gives the foreign key in mysql
	@ManyToOne
	@JoinColumn(name = "university_id", insertable = false, updatable = false)
	private University university;
	@OneToMany(mappedBy = "room", fetch = FetchType.EAGER)
	@Fetch(FetchMode.SUBSELECT)
	private List<Course> courses = new ArrayList<>();

	public Room() {}

	public Room(double capacity, String number, String universityId) {
		this.capacity = capacity;
		this.number = number;
		this.universityId = universityId;
	}

	public double getCapacity() { return capacity; }
	public void setCapacity(double capacity) { this.capacity = capacity; }
	public String getNumber() { return number; }
	public void setNumber(String number) { this.number = number; }
	public String getUniversityId() { return universityId; }
	public void setUniversityId(String universityId) { this.universityId = universityId; }
	@JsonIgnore
	public List<Course> getCourses() { return courses; }
	public void setCourses(List<Course> courses) { this.courses = courses; }
}
