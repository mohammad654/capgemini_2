package com.codewithmohammad.store.service;

import com.codewithmohammad.store.entities.Tag;
import com.codewithmohammad.store.repositories.TagRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class TagService {
    
    @PersistenceContext
    private EntityManager entityManager;
    
    private final TagRepository tagRepository;
    
    public TagService(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }
    
    // Criteria Query - Find all tags
    @Transactional(readOnly = true)
    public void findAllTagsUsingCriteria() {
        System.out.println("\n=========== Criteria Query: Find All Tags ===========");
        
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Tag> query = cb.createQuery(Tag.class);
        Root<Tag> root = query.from(Tag.class);
        
        query.select(root);
        
        List<Tag> tags = entityManager.createQuery(query).getResultList();
        
        tags.forEach(tag -> {
            System.out.println("Tag ID: " + tag.getId() + ", Name: " + tag.getName());
        });
        System.out.println("Total tags found: " + tags.size());
        System.out.println("==========================================================");
    }
    
    // Criteria Query - Find tags by name (contains)
    @Transactional(readOnly = true)
    public void findTagsByNameContains(String searchTerm) {
        System.out.println("\n=========== Criteria Query: Find Tags by Name Contains '" + searchTerm + "' ===========");
        
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Tag> query = cb.createQuery(Tag.class);
        Root<Tag> root = query.from(Tag.class);
        
        // Create LIKE predicate with wildcards
        Predicate namePredicate = cb.like(cb.lower(root.get("name")), "%" + searchTerm.toLowerCase() + "%");
        query.where(namePredicate);
        
        List<Tag> tags = entityManager.createQuery(query).getResultList();
        
        tags.forEach(tag -> {
            System.out.println("Tag ID: " + tag.getId() + ", Name: " + tag.getName());
        });
        System.out.println("Total tags found: " + tags.size());
        System.out.println("==========================================================");
    }
    
    // Criteria Query - Find tags by exact name
    @Transactional(readOnly = true)
    public void findTagByExactName(String name) {
        System.out.println("\n=========== Criteria Query: Find Tag by Exact Name '" + name + "' ===========");
        
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Tag> query = cb.createQuery(Tag.class);
        Root<Tag> root = query.from(Tag.class);
        
        // Create equal predicate
        Predicate namePredicate = cb.equal(root.get("name"), name);
        query.where(namePredicate);
        
        List<Tag> tags = entityManager.createQuery(query).getResultList();
        
        if (tags.isEmpty()) {
            System.out.println("No tag found with name: " + name);
        } else {
            tags.forEach(tag -> {
                System.out.println("Tag ID: " + tag.getId() + ", Name: " + tag.getName());
            });
        }
        System.out.println("==========================================================");
    }
    
    // Criteria Query - Find tags with multiple conditions (OR)
    @Transactional(readOnly = true)
    public void findTagsWithOrConditions(String name1, String name2) {
        System.out.println("\n=========== Criteria Query: Find Tags with OR conditions ===========");
        
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Tag> query = cb.createQuery(Tag.class);
        Root<Tag> root = query.from(Tag.class);
        
        // Create OR predicate
        Predicate condition1 = cb.like(root.get("name"), "%" + name1 + "%");
        Predicate condition2 = cb.like(root.get("name"), "%" + name2 + "%");
        Predicate orPredicate = cb.or(condition1, condition2);
        
        query.where(orPredicate);
        
        List<Tag> tags = entityManager.createQuery(query).getResultList();
        
        tags.forEach(tag -> {
            System.out.println("Tag ID: " + tag.getId() + ", Name: " + tag.getName());
        });
        System.out.println("Total tags found: " + tags.size());
        System.out.println("==========================================================");
    }
    
    // Criteria Query - Find tags ordered by name
    @Transactional(readOnly = true)
    public void findTagsOrderedByName() {
        System.out.println("\n=========== Criteria Query: Find Tags Ordered by Name ===========");
        
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Tag> query = cb.createQuery(Tag.class);
        Root<Tag> root = query.from(Tag.class);
        
        query.select(root);
        query.orderBy(cb.asc(root.get("name")));
        
        List<Tag> tags = entityManager.createQuery(query).getResultList();
        
        tags.forEach(tag -> {
            System.out.println("Tag ID: " + tag.getId() + ", Name: " + tag.getName());
        });
        System.out.println("==========================================================");
    }
    
    // Criteria Query - Dynamic query with optional parameters
    @Transactional(readOnly = true)
    public void findTagsDynamic(String nameFilter, Integer minId, Integer maxId) {
        System.out.println("\n=========== Criteria Query: Dynamic Search ===========");
        System.out.println("Filters - Name: " + nameFilter + ", MinId: " + minId + ", MaxId: " + maxId);
        
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Tag> query = cb.createQuery(Tag.class);
        Root<Tag> root = query.from(Tag.class);
        
        List<Predicate> predicates = new ArrayList<>();
        
        // Add name filter if provided
        if (nameFilter != null && !nameFilter.isEmpty()) {
            predicates.add(cb.like(cb.lower(root.get("name")), "%" + nameFilter.toLowerCase() + "%"));
        }
        
        // Add min ID filter if provided
        if (minId != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get("id"), minId));
        }
        
        // Add max ID filter if provided
        if (maxId != null) {
            predicates.add(cb.lessThanOrEqualTo(root.get("id"), maxId));
        }
        
        // Combine all predicates with AND
        if (!predicates.isEmpty()) {
            query.where(cb.and(predicates.toArray(new Predicate[0])));
        }
        
        List<Tag> tags = entityManager.createQuery(query).getResultList();
        
        tags.forEach(tag -> {
            System.out.println("Tag ID: " + tag.getId() + ", Name: " + tag.getName());
        });
        System.out.println("Total tags found: " + tags.size());
        System.out.println("==========================================================");
    }
    
    // Criteria Query - Count tags
    @Transactional(readOnly = true)
    public void countTagsUsingCriteria() {
        System.out.println("\n=========== Criteria Query: Count Tags ===========");
        
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Long> query = cb.createQuery(Long.class);
        Root<Tag> root = query.from(Tag.class);
        
        query.select(cb.count(root));
        
        Long count = entityManager.createQuery(query).getSingleResult();
        
        System.out.println("Total number of tags: " + count);
        System.out.println("==========================================================");
    }
    
    // Criteria Query - Pagination example
    @Transactional(readOnly = true)
    public void findTagsWithPagination(int pageNumber, int pageSize) {
        System.out.println("\n=========== Criteria Query: Pagination (Page " + pageNumber + ", Size " + pageSize + ") ===========");
        
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Tag> query = cb.createQuery(Tag.class);
        Root<Tag> root = query.from(Tag.class);
        
        query.select(root);
        query.orderBy(cb.asc(root.get("id")));
        
        List<Tag> tags = entityManager.createQuery(query)
                .setFirstResult(pageNumber * pageSize)
                .setMaxResults(pageSize)
                .getResultList();
        
        tags.forEach(tag -> {
            System.out.println("Tag ID: " + tag.getId() + ", Name: " + tag.getName());
        });
        System.out.println("Tags on this page: " + tags.size());
        System.out.println("==========================================================");
    }
}
