package com.capgemini.employeeskills.controller;

import com.capgemini.employeeskills.dto.request.EmployeeRequestDTO;
import com.capgemini.employeeskills.dto.response.EmployeeResponseDTO;
import com.capgemini.employeeskills.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // ═══════════════════════════════════════════════════════════
    // CREATE - POST /api/employees (ADMIN only)
    // ═══════════════════════════════════════════════════════════
    
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<EmployeeResponseDTO> createEmployee(
            @Valid @RequestBody EmployeeRequestDTO requestDTO) {
        
        EmployeeResponseDTO response = employeeService.createEmployee(requestDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED); // 201
    }

    // ═══════════════════════════════════════════════════════════
    // READ - GET /api/employees/{id} (USER and ADMIN)
    // ═══════════════════════════════════════════════════════════
    
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<EmployeeResponseDTO> getEmployeeById(@PathVariable Long id) {
        EmployeeResponseDTO response = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(response); // 200
    }

    // ═══════════════════════════════════════════════════════════
    // READ - GET /api/employees (USER and ADMIN)
    // ═══════════════════════════════════════════════════════════
    
    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<EmployeeResponseDTO>> getAllEmployees() {
        List<EmployeeResponseDTO> response = employeeService.getAllEmployees();
        return ResponseEntity.ok(response); // 200
    }

    // ═══════════════════════════════════════════════════════════
    // UPDATE - PUT /api/employees/{id} (ADMIN only)
    // ═══════════════════════════════════════════════════════════
    
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<EmployeeResponseDTO> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeRequestDTO requestDTO) {
        
        EmployeeResponseDTO response = employeeService.updateEmployee(id, requestDTO);
        return ResponseEntity.ok(response); // 200
    }

    // ═══════════════════════════════════════════════════════════
    // DELETE - DELETE /api/employees/{id} (ADMIN only)
    // ═══════════════════════════════════════════════════════════
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build(); // 204
    }

    // ═══════════════════════════════════════════════════════════
    // RELATIONSHIP MANAGEMENT
    // ═══════════════════════════════════════════════════════════
    
    @PostMapping("/{employeeId}/skills/{skillId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<EmployeeResponseDTO> addSkillToEmployee(
            @PathVariable Long employeeId,
            @PathVariable Long skillId) {
        
        EmployeeResponseDTO response = employeeService.addSkillToEmployee(employeeId, skillId);
        return ResponseEntity.ok(response); // 200
    }

    @DeleteMapping("/{employeeId}/skills/{skillId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<EmployeeResponseDTO> removeSkillFromEmployee(
            @PathVariable Long employeeId,
            @PathVariable Long skillId) {
        
        EmployeeResponseDTO response = employeeService.removeSkillFromEmployee(employeeId, skillId);
        return ResponseEntity.ok(response); // 200
    }

    // ═══════════════════════════════════════════════════════════
    // QUERY ENDPOINTS
    // ═══════════════════════════════════════════════════════════
    
    @GetMapping("/department/{department}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<EmployeeResponseDTO>> getEmployeesByDepartment(
            @PathVariable String department) {
        
        List<EmployeeResponseDTO> response = employeeService.getEmployeesByDepartment(department);
        return ResponseEntity.ok(response); // 200
    }

    @GetMapping("/search")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<EmployeeResponseDTO>> searchEmployees(
            @RequestParam String term) {
        
        List<EmployeeResponseDTO> response = employeeService.searchEmployees(term);
        return ResponseEntity.ok(response); // 200
    }
}