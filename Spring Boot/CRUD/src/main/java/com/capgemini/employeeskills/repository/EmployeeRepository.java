package com.capgemini.employeeskills.repository;

import com.capgemini.employeeskills.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Employee entity
 * 
 * Spring Data JPA automatically implements this interface at runtime
 * No need to write implementation code!
 */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // ═══════════════════════════════════════════════════════════
    // AUTOMATIC CRUD METHODS (Inherited from JpaRepository)
    // ═══════════════════════════════════════════════════════════
    // save(Employee employee)           - Create or Update
    // findById(Long id)                 - Find by ID
    // findAll()                         - Get all employees
    // deleteById(Long id)               - Delete by ID
    // count()                           - Count all employees
    // existsById(Long id)               - Check if exists

    // ═══════════════════════════════════════════════════════════
    // CUSTOM QUERY METHODS (Derived from method name)
    // ═══════════════════════════════════════════════════════════

    /**
     * Find employee by email
     * Spring generates: SELECT * FROM employees WHERE email = ?
     */
    Optional<Employee> findByEmail(String email);

    /**
     * Check if email exists
     * Spring generates: SELECT COUNT(*) > 0 FROM employees WHERE email = ?
     */
    boolean existsByEmail(String email);

    /**
     * Find employees by department
     * Spring generates: SELECT * FROM employees WHERE department = ?
     */
    List<Employee> findByDepartment(String department);

    /**
     * Find employees by position
     */
    List<Employee> findByPosition(String position);

    /**
     * Find employees by first name (case-insensitive)
     * Spring generates: SELECT * FROM employees WHERE LOWER(first_name) = LOWER(?)
     */
    List<Employee> findByFirstNameIgnoreCase(String firstName);

    /**
     * Find employees by last name containing text (partial match)
     * Spring generates: SELECT * FROM employees WHERE last_name LIKE %?%
     */
    List<Employee> findByLastNameContaining(String lastName);

    /**
     * Find employees by department and position
     */
    List<Employee> findByDepartmentAndPosition(String department, String position);

    // ═══════════════════════════════════════════════════════════
    // CUSTOM JPQL QUERIES (Using @Query annotation)
    // ═══════════════════════════════════════════════════════════

    /**
     * Find employees with specific skill
     * Uses JPQL (Java Persistence Query Language)
     */
    @Query("SELECT DISTINCT e FROM Employee e JOIN e.skills s WHERE s.id = :skillId")
    List<Employee> findEmployeesBySkillId(@Param("skillId") Long skillId);

    /**
     * Find employees with skill name
     */
    @Query("SELECT DISTINCT e FROM Employee e JOIN e.skills s WHERE s.skillName = :skillName")
    List<Employee> findEmployeesBySkillName(@Param("skillName") String skillName);

    /**
     * Find employees with multiple skills (has ALL specified skills)
     */
    @Query("SELECT e FROM Employee e JOIN e.skills s WHERE s.id IN :skillIds " +
           "GROUP BY e.id HAVING COUNT(DISTINCT s.id) = :skillCount")
    List<Employee> findEmployeesWithAllSkills(@Param("skillIds") List<Long> skillIds, 
                                               @Param("skillCount") long skillCount);

    /**
     * Search employees by name or email (full-text search)
     */
    @Query("SELECT e FROM Employee e WHERE " +
           "LOWER(e.firstName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(e.lastName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(e.email) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<Employee> searchEmployees(@Param("searchTerm") String searchTerm);

    // ═══════════════════════════════════════════════════════════
    // NATIVE SQL QUERIES (For complex database-specific queries)
    // ═══════════════════════════════════════════════════════════

    /**
     * Count employees by department (Native SQL)
     */
    @Query(value = "SELECT COUNT(*) FROM employees WHERE department = :department", 
           nativeQuery = true)
    long countByDepartmentNative(@Param("department") String department);
}