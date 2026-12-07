package com.example.universitymanagement.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class University extends BaseEntity {
	@NotBlank(message = "University name is required")
	@Size(min = 2, max = 100, message = "University name must be between 2 and 100 characters")
	private String name;
	@NotBlank(message = "City is required")
	@Size(min = 2, max = 100, message = "City must be between 2 and 100 characters")
	private String city;
	@OneToMany(mappedBy = "university", fetch = FetchType.EAGER)
	@Fetch(FetchMode.SUBSELECT)
	private List<Department> departments = new ArrayList<>();
	@OneToMany(mappedBy = "university", fetch = FetchType.EAGER)
	@Fetch(FetchMode.SUBSELECT)
	private List<Room> rooms = new ArrayList<>();

	public University() {}

	public University(String name, String city) {
		this.name = name;
		this.city = city;
	}

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public String getCity() { return city; }
	public void setCity(String city) { this.city = city; }
	@JsonIgnore
	public List<Department> getDepartments() { return departments; }
	public void setDepartments(List<Department> departments) { this.departments = departments; }
	@JsonIgnore
	public List<Room> getRooms() { return rooms; }
	public void setRooms(List<Room> rooms) { this.rooms = rooms; }
}
