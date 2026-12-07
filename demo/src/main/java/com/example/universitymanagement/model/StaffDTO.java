package com.example.universitymanagement.model;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class StaffDTO {
    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;
    @NotBlank(message = "Staff type is required")
    @Pattern(regexp = "teacher|assistant", flags = Pattern.Flag.CASE_INSENSITIVE, message = "Staff type must be teacher or assistant")
    private String type; // "teacher" or "assistant"
    private String id;

    // Teacher specific fields
    private String title;
    private String departmentId;
    private String email;
    private LocalDate hireDate;
    
    // Assistant specific fields (as String, to be parsed into Enum later)
    private String assistantRole;

    public StaffDTO() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDepartmentId() { return departmentId; }
    public void setDepartmentId(String departmentId) { this.departmentId = departmentId; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public LocalDate getHireDate() { return hireDate; }
    public void setHireDate(LocalDate hireDate) { this.hireDate = hireDate; }

    public String getAssistantRole() { return assistantRole; }
    public void setAssistantRole(String assistantRole) { this.assistantRole = assistantRole; }
}