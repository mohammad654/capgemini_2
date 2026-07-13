package com.capgemini.employeeskills.controller;

import com.capgemini.employeeskills.dto.request.SkillRequestDTO;
import com.capgemini.employeeskills.dto.response.SkillResponseDTO;
import com.capgemini.employeeskills.service.SkillService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/skills")
public class SkillController {

    private final SkillService skillService;

    public SkillController(SkillService skillService) {
        this.skillService = skillService;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SkillResponseDTO> createSkill(
            @Valid @RequestBody SkillRequestDTO requestDTO) {
        
        SkillResponseDTO response = skillService.createSkill(requestDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED); // 201
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<SkillResponseDTO> getSkillById(@PathVariable Long id) {
        SkillResponseDTO response = skillService.getSkillById(id);
        return ResponseEntity.ok(response); // 200
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<SkillResponseDTO>> getAllSkills() {
        List<SkillResponseDTO> response = skillService.getAllSkills();
        return ResponseEntity.ok(response); // 200
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SkillResponseDTO> updateSkill(
            @PathVariable Long id,
            @Valid @RequestBody SkillRequestDTO requestDTO) {
        
        SkillResponseDTO response = skillService.updateSkill(id, requestDTO);
        return ResponseEntity.ok(response); // 200
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteSkill(@PathVariable Long id) {
        skillService.deleteSkill(id);
        return ResponseEntity.noContent().build(); // 204
    }

    @GetMapping("/category/{category}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<SkillResponseDTO>> getSkillsByCategory(
            @PathVariable String category) {
        
        List<SkillResponseDTO> response = skillService.getSkillsByCategory(category);
        return ResponseEntity.ok(response); // 200
    }
}