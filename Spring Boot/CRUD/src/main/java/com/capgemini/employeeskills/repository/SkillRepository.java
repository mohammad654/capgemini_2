package com.capgemini.employeeskills.repository;

import com.capgemini.employeeskills.model.Skill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

/**
 * Repository interface for Skill entity
 */
@Repository
public interface SkillRepository extends JpaRepository<Skill, Long> {

    // ═══════════════════════════════════════════════════════════
    // CUSTOM QUERY METHODS (Derived from method name)
    // ═══════════════════════════════════════════════════════════

    /**
     * Find skill by name
     */
    Optional<Skill> findBySkillName(String skillName);

    /**
     * Check if skill name exists
     */
    boolean existsBySkillName(String skillName);

    /**
     * Find skills by category
     */
    List<Skill> findByCategory(String category);

    /**
     * Find skills where name contains text (case-insensitive)
     */
    List<Skill> findBySkillNameContainingIgnoreCase(String skillName);

    /**
     * Find all skills by IDs
     */
    List<Skill> findByIdIn(Set<Long> ids);

    // ═══════════════════════════════════════════════════════════
    // CUSTOM JPQL QUERIES
    // ═══════════════════════════════════════════════════════════

    /**
     * Find skills associated with specific employee
     */
    @Query("SELECT s FROM Skill s JOIN s.employees e WHERE e.id = :employeeId")
    List<Skill> findSkillsByEmployeeId(@Param("employeeId") Long employeeId);

    /**
     * Find most popular skills (ordered by employee count)
     */
    @Query("SELECT s FROM Skill s LEFT JOIN s.employees e " +
           "GROUP BY s.id ORDER BY COUNT(e) DESC")
    List<Skill> findMostPopularSkills();

    /**
     * Find skills by category with employee count
     */
    @Query("SELECT s FROM Skill s WHERE s.category = :category")
    List<Skill> findSkillsByCategory(@Param("category") String category);

    /**
     * Count employees with specific skill
     */
    @Query("SELECT COUNT(DISTINCT e) FROM Skill s JOIN s.employees e WHERE s.id = :skillId")
    long countEmployeesBySkillId(@Param("skillId") Long skillId);
}