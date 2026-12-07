package com.example.universitymanagement.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotNull;

@Entity
public class Assistant extends Staff {
	@NotNull(message = "Assistant role is required")
	@Enumerated(EnumType.STRING)
	private AssistantRole role;

	public Assistant() {}

	public Assistant(String name, AssistantRole role) {
		super(name);
		this.role = role;
	}

	public AssistantRole getRole() { return role; }
	public void setRole(AssistantRole role) { this.role = role; }
}
