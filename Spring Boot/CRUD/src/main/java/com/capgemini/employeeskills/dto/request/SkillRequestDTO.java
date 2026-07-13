package com.capgemini.employeeskills.dto.request;

import jakarta.validation.constraints.*;

public class SkillRequestDTO {

    @NotBlank(message = "Skill name is required")
    @Size(min = 2, max = 100, message = "Skill name must be between 2 and 100 characters")
    private String skillName;

    @Size(max = 500, message = "Description must not exceed 500 characters")
    private String description;

    @Size(max = 50, message = "Category must not exceed 50 characters")
    private String category;

    // Constructors
    public SkillRequestDTO() {}

    public SkillRequestDTO(String skillName, String description, String category) {
        this.skillName = skillName;
        this.description = description;
        this.category = category;
    }

    // Getters and Setters
    public String getSkillName() { return skillName; }
    public void setSkillName(String skillName) { this.skillName = skillName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}