
package com.codewithmohammad.store.repositories;

// Import for working with lists
import java.util.List;
// Import for Optional wrapper to handle null values safely
import java.util.Optional;

// Import for eager fetching of entity associations to avoid N+1 problem
import org.springframework.data.jpa.repository.EntityGraph;
// Import for JpaRepository interface that provides CRUD operations
import org.springframework.data.jpa.repository.JpaRepository;
// Import to mark methods that modify data (INSERT, UPDATE, DELETE)
import org.springframework.data.jpa.repository.Modifying;
// Import for writing custom JPQL/SQL queries
import org.springframework.data.jpa.repository.Query;
// Import for binding method parameters to query parameters
import org.springframework.data.repository.query.Param;

// Import for the DTO projection interface
import com.codewithmohammad.store.dtos.UserSummary;
// Import for the User entity
import com.codewithmohammad.store.entities.User;

/**
 * Repository interface for User entity.
 * Extends JpaRepository<User, Long> where User is the entity type and Long is the ID type.
 * Spring Data JPA automatically implements this interface at runtime.
 */
public interface UserRepository extends JpaRepository<User, Long> {
    
    // ============== DERIVED QUERY METHODS ==============
    // Spring Data JPA automatically generates queries from method names
    
    // Finds users where name matches the pattern (supports SQL LIKE with %)
    // Example: findByNameLike("%John%") finds all users with "John" in their name
    List<User> findByNameLike(String name);
    
    // Finds users where name does NOT match the pattern
    // Example: findByNameNotLike("%Admin%") excludes users with "Admin" in name
    List<User> findByNameNotLike(String name);
    
    // Finds users where name contains the given substring (Spring adds % automatically)
    // Example: findByNameContaining("John") is equivalent to LIKE '%John%'
    List<User> findByNameContaining(String name);
    
    // Finds users where name starts with the given prefix
    // Example: findByNameStartingWith("Jo") matches "John", "Joe", etc.
    List<User> findByNameStartingWith(String name);
    
    // Finds users where name ends with the given suffix, ignoring case
    // Example: findByNameEndingWithIgnoreCase("son") matches "Johnson", "ANDERSON", etc.
    List<User> findByNameEndingWithIgnoreCase(String name);

    // Finds users with ID greater than the specified value
    // Example: findByIdGreaterThan(5L) returns users with ID 6, 7, 8, etc.
    List<User> findByIdGreaterThan(Long id);
    
    // Finds users with ID greater than or equal to the specified value
    // Example: findByIdGreaterThanEqual(5L) returns users with ID 5, 6, 7, etc.
    List<User> findByIdGreaterThanEqual(Long id);
    
    // Finds users with ID less than the specified value
    // Example: findByIdLessThan(5L) returns users with ID 1, 2, 3, 4
    List<User> findByIdLessThan(Long id);
    
    // Finds users with ID in the specified range (inclusive)
    // Example: findByIdBetween(5L, 10L) returns users with ID 5, 6, 7, 8, 9, 10
    List<User> findByIdBetween(Long startId, Long endId);

    // Finds users by name and orders results by name in ascending order
    // Example: findByNameOrderByNameAsc("John") returns all Johns sorted A-Z
    List<User> findByNameOrderByNameAsc(String name);

    // Finds the top 3 users ordered by name in descending order (Z-A)
    // Example: Returns 3 users with names starting from Z towards A
    List<User> findTop3ByOrderByNameDesc();
    
    // Finds the first 3 users ordered by name in ascending order (A-Z)
    // Example: Returns 3 users with names starting from A towards Z
    List<User> findFirst3ByOrderByNameAsc();

    // ============== CUSTOM QUERY METHODS ==============
    
    // Example of native SQL query (commented out)
    // @Query with nativeQuery=true executes raw SQL directly on the database
    // @Query(value= "SELECT * FROM User u WHERE u.id between :min and :max ORDER BY u.name ASC", nativeQuery = true)
    
    // JPQL (Java Persistence Query Language) query - works with entity objects, not tables
    // Searches for users with ID between min and max, ordered by name
    // :min and :max are named parameters bound using @Param
    @Query("SELECT u FROM User u WHERE u.id between :min and :max ORDER BY u.name ASC")
    List<User> searchByIdUsers(@Param("min") Long min, @Param("max") Long max);

    // JPQL query that returns a count instead of entities
    // Counts how many users have IDs in the specified range
    @Query("SELECT COUNT(*) FROM User u WHERE u.id between :min and :max")
    Long countByIdUsers(@Param("min") Long min, @Param("max") Long max);

    // @Modifying indicates this query modifies data (UPDATE/DELETE)
    // Must be used with @Transactional in the service layer
    // Updates the name of a user with the specified ID
    @Modifying
    @Query("UPDATE User u SET u.name = :name WHERE u.id = :id")
    public void updateUserNameById(@Param("name") String name, @Param("id") Long id);

    // Returns a DTO projection (UserSummary interface) containing only id and name
    // Uses interface projection - Spring maps query results to getter methods
    // "as id" and "as name" aliases must match the getter method names in UserSummary
    @Query("SELECT u.id as id, u.name as name FROM User u WHERE u.id = :id")
    List<UserSummary> getUserIdAndName(@Param("id") Long id);

    // @EntityGraph eagerly fetches specified associations to prevent N+1 query problem
    // Without this, accessing user.getAddress() would trigger separate queries
    // attributePaths specifies which relationships to fetch in a single JOIN query
    // Finds a user by email and eagerly loads address, tags, favoriteProducts, and profile
    @EntityGraph(attributePaths = {"address", "tags", "favoriteProducts", "profile"})
    Optional<User> findUserByEmail(String email);

    // Overrides the default findAll() method to eagerly fetch the address relationship
    // Prevents N+1 problem when iterating over users and accessing their addresses
    // Single JOIN query instead of 1 query for users + N queries for addresses
    @EntityGraph(attributePaths = "address")
    List<User> findAll();

}
