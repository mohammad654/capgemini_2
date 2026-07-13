package com.capgemini.employeeskills.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonManagedReference;

/**
 * Employee Entity - Represents the 'employees' table in the database
 * 
 * This class demonstrates:
 * - JPA entity mapping
 * - Many-to-Many relationship with Skill
 * - Automatic timestamp management
 * - Cascade operations
 */
@Entity // ① Marks this class as a JPA entity (database table)
@Table(name = "employees") // ② Specifies the exact table name
public class Employee {

    // ═══════════════════════════════════════════════════════════
    // PRIMARY KEY CONFIGURATION
    // ═══════════════════════════════════════════════════════════
    
    @Id // ③ Marks this field as the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // ④ Auto-increment (MySQL AUTO_INCREMENT)
    @Column(name = "employee_id") // ⑤ Custom column name in database
    private Long id;

    // ═══════════════════════════════════════════════════════════
    // BASIC ATTRIBUTES WITH CONSTRAINTS
    // ═══════════════════════════════════════════════════════════
    
    @Column(
        name = "first_name", 
        nullable = false,      // NOT NULL constraint
        length = 50            // VARCHAR(50)
    )
    private String firstName;

    @Column(
        name = "last_name",
        nullable = false,
        length = 50
    )
    private String lastName;

    @Column(
        name = "email",           // Column name in database
        nullable = false,         // NOT NULL constraint
        unique = true,            // UNIQUE constraint
        length = 100,             // VARCHAR(100)
        updatable = true,         // Can be updated? (default: true)
        insertable = true        // Can be inserted? (default: true)
        // columnDefinition = "TEXT" // Custom SQL type
        )
    private String email;

    @Column(
        name = "department",
        length = 50
    )
    private String department;

    @Column(
        name = "position",
        length = 50
    )
    private String position;

    // ═══════════════════════════════════════════════════════════
    // MANY-TO-MANY RELATIONSHIP WITH SKILLS
    // ═══════════════════════════════════════════════════════════
    
    @ManyToMany(
        fetch = FetchType.LAZY,    // ⑥ Load skills only when accessed (performance optimization)
        cascade = {
            CascadeType.PERSIST,   // ⑦ When saving employee, also save new skills
            CascadeType.MERGE      // When updating employee, also update skills
        }
    )
    @JoinTable(                    // ⑧ Creates junction/bridge table
        name = "employee_skills",  // Junction table name
        joinColumns = @JoinColumn(
            name = "employee_id",  // Foreign key to employees table
            referencedColumnName = "employee_id"
        ),
        inverseJoinColumns = @JoinColumn(
            name = "skill_id",     // Foreign key to skills table
            referencedColumnName = "skill_id"
        )
    )
    @JsonManagedReference  // Add this
    private Set<Skill> skills = new HashSet<>(); // ⑨ Use Set to avoid duplicates

    // ═══════════════════════════════════════════════════════════
    // AUDIT FIELDS (Timestamps)
    // ═══════════════════════════════════════════════════════════
    
    @Column(
        name = "created_at",
        nullable = false,
        updatable = false          // ⑩ Prevent modification after creation
    )
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // ═══════════════════════════════════════════════════════════
    // LIFECYCLE CALLBACKS (Automatic Timestamp Management)
    // ═══════════════════════════════════════════════════════════
    
    @PrePersist // ⑪ Called automatically BEFORE inserting into database
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate // ⑫ Called automatically BEFORE updating in database
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // ═══════════════════════════════════════════════════════════
    // CONSTRUCTORS
    // ═══════════════════════════════════════════════════════════
    
    // Default constructor required by JPA
    public Employee() {
    }

    // Constructor for easy object creation
    public Employee(String firstName, String lastName, String email, 
                    String department, String position) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.department = department;
        this.position = position;
    }

    // ═══════════════════════════════════════════════════════════
    // HELPER METHODS FOR MANAGING RELATIONSHIPS
    // ═══════════════════════════════════════════════════════════
    
    /**
     * Add a skill to this employee (manages both sides of relationship)
     */
    public void addSkill(Skill skill) {
        this.skills.add(skill);
        skill.getEmployees().add(this); // Keep both sides in sync
    }

    /**
     * Remove a skill from this employee
     */
    public void removeSkill(Skill skill) {
        this.skills.remove(skill);
        skill.getEmployees().remove(this);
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

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public Set<Skill> getSkills() {
        return skills;
    }

    public void setSkills(Set<Skill> skills) {
        this.skills = skills;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    // ═══════════════════════════════════════════════════════════
    // EQUALS, HASHCODE, TOSTRING (Important for Collections)
    // ═══════════════════════════════════════════════════════════
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return id != null && id.equals(employee.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", department='" + department + '\'' +
                ", position='" + position + '\'' +
                '}';
    }
}