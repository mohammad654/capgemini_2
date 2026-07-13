package com.capgemini.employeeskills.model;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

/**
 * Skill Entity - Represents the 'skills' table in the database
 * 
 * Demonstrates:
 * - Bidirectional Many-to-Many relationship
 * - mappedBy attribute (indicates the non-owning side)
 * - JsonIgnore to prevent infinite recursion in JSON serialization
 */
@Entity
@Table(name = "skills")
public class Skill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "skill_id")
    private Long id;

    @Column(
        name = "skill_name",
        nullable = false,
        unique = true,         // Each skill name must be unique
        length = 100
    )
    private String skillName;

    @Column(
        name = "description",
        columnDefinition = "TEXT" // Use TEXT type for longer descriptions
    )
    private String description;

    @Column(
        name = "category",
        length = 50
    )
    private String category; // e.g., "Programming", "Database", "Cloud"

    // ═══════════════════════════════════════════════════════════
    // MANY-TO-MANY RELATIONSHIP (Non-Owning Side)
    // ═══════════════════════════════════════════════════════════
    
    @ManyToMany(
        mappedBy = "skills",   // ⑬ References the 'skills' field in Employee entity
        fetch = FetchType.LAZY // (This side doesn't control the relationship)
    )
    @JsonBackReference  // Add this
    private Set<Employee> employees = new HashSet<>();

    // ═══════════════════════════════════════════════════════════
    // AUDIT FIELDS
    // ═══════════════════════════════════════════════════════════
    
    @Column(
        name = "created_at",
        nullable = false,
        updatable = false
    )
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // ═══════════════════════════════════════════════════════════
    // CONSTRUCTORS
    // ═══════════════════════════════════════════════════════════
    
    public Skill() {
    }

    public Skill(String skillName, String description, String category) {
        this.skillName = skillName;
        this.description = description;
        this.category = category;
    }

    // ═══════════════════════════════════════════════════════════
    // GETTERS AND SETTERS
    // ═══════════════════════════════════════════════════════════
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSkillName() {
        return skillName;
    }

    public void setSkillName(String skillName) {
        this.skillName = skillName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Set<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(Set<Employee> employees) {
        this.employees = employees;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    // ═══════════════════════════════════════════════════════════
    // EQUALS, HASHCODE, TOSTRING
    // ═══════════════════════════════════════════════════════════
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Skill skill = (Skill) o;
        return id != null && id.equals(skill.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "Skill{" +
                "id=" + id +
                ", skillName='" + skillName + '\'' +
                ", category='" + category + '\'' +
                '}';
    }
}