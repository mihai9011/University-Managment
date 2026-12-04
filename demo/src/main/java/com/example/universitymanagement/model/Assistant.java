package com.example.universitymanagement.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Entity
public class Assistant extends Staff {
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
