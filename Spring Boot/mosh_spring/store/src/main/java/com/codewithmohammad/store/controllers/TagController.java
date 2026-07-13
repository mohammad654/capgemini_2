package com.codewithmohammad.store.controllers;

import com.codewithmohammad.store.entities.Tag;
import com.codewithmohammad.store.repositories.TagRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tags")
public class TagController {
    
    @PersistenceContext
    private EntityManager entityManager;
    
    private final TagRepository tagRepository;
    
    public TagController(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }
    
    // GET all tags
    @GetMapping
    public ResponseEntity<List<Tag>> getAllTags() {
        List<Tag> tags = tagRepository.findAll();
        return ResponseEntity.ok(tags);
    }
    
    // GET tag by ID
    @GetMapping("/{id}")
    public ResponseEntity<Tag> getTagById(@PathVariable Integer id) {
        Optional<Tag> tag = tagRepository.findById(id);
        return tag.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    // POST - Create new tag
    @PostMapping
    public ResponseEntity<Tag> createTag(@RequestBody Tag tag) {
        Tag savedTag = tagRepository.save(tag);
        return ResponseEntity.ok(savedTag);
    }
    
    // PUT - Update tag
    @PutMapping("/{id}")
    public ResponseEntity<Tag> updateTag(@PathVariable Integer id, @RequestBody Tag tag) {
        if (!tagRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        tag.setId(id);
        Tag updatedTag = tagRepository.save(tag);
        return ResponseEntity.ok(updatedTag);
    }
    
    // DELETE tag
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTag(@PathVariable Integer id) {
        if (!tagRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        tagRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
    
    // GET tags using Criteria Query with filters
    @GetMapping("/search")
    @Transactional(readOnly = true)
    public ResponseEntity<List<Tag>> searchTags(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Integer minId,
            @RequestParam(required = false) Integer maxId) {
        
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Tag> query = cb.createQuery(Tag.class);
        Root<Tag> root = query.from(Tag.class);
        
        List<Predicate> predicates = new ArrayList<>();
        
        if (name != null && !name.isEmpty()) {
            predicates.add(cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%"));
        }
        
        if (minId != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get("id"), minId));
        }
        
        if (maxId != null) {
            predicates.add(cb.lessThanOrEqualTo(root.get("id"), maxId));
        }
        
        if (!predicates.isEmpty()) {
            query.where(cb.and(predicates.toArray(new Predicate[0])));
        }
        
        query.orderBy(cb.asc(root.get("name")));
        
        List<Tag> tags = entityManager.createQuery(query).getResultList();
        return ResponseEntity.ok(tags);
    }
    
    // GET tags with pagination
    @GetMapping("/page")
    @Transactional(readOnly = true)
    public ResponseEntity<List<Tag>> getTagsWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Tag> query = cb.createQuery(Tag.class);
        Root<Tag> root = query.from(Tag.class);
        
        query.select(root);
        query.orderBy(cb.asc(root.get("id")));
        
        List<Tag> tags = entityManager.createQuery(query)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
        
        return ResponseEntity.ok(tags);
    }
}
