package com.example.universitymanagement.model;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({
    @JsonSubTypes.Type(value = Teacher.class, name = "teacher"),
    @JsonSubTypes.Type(value = Assistant.class, name = "assistant")
})
@Entity
// teachers and assistants share one staff table
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public abstract class Staff extends BaseEntity {
	@NotBlank(message = "Name is required")
	@Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
	private String name;
	@OneToMany(mappedBy = "staff", fetch = FetchType.EAGER)
	@Fetch(FetchMode.SUBSELECT)
	private List<TeachingAssignment> assignments = new ArrayList<>();

	protected Staff() {}

	protected Staff(String name) {
		this.name = name;
	}

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	@JsonIgnore
	public List<TeachingAssignment> getAssignments() { return assignments; }
	public void setAssignments(List<TeachingAssignment> assignments) { this.assignments = assignments; }
}
