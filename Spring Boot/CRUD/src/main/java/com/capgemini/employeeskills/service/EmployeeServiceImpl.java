package com.capgemini.employeeskills.service;

import com.capgemini.employeeskills.dto.request.EmployeeRequestDTO;
import com.capgemini.employeeskills.dto.response.EmployeeResponseDTO;
import com.capgemini.employeeskills.dto.response.SkillResponseDTO;
import com.capgemini.employeeskills.exception.DuplicateResourceException;
import com.capgemini.employeeskills.exception.ResourceNotFoundException;
import com.capgemini.employeeskills.model.Employee;
import com.capgemini.employeeskills.model.Skill;
import com.capgemini.employeeskills.repository.EmployeeRepository;
import com.capgemini.employeeskills.repository.SkillRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final SkillRepository skillRepository;

    // Constructor injection (recommended over field injection)
    public EmployeeServiceImpl(EmployeeRepository employeeRepository, 
                               SkillRepository skillRepository) {
        this.employeeRepository = employeeRepository;
        this.skillRepository = skillRepository;
    }

    @Override
    public EmployeeResponseDTO createEmployee(EmployeeRequestDTO requestDTO) {
        // Business validation: Check if email already exists
        if (employeeRepository.existsByEmail(requestDTO.getEmail())) {
            throw new DuplicateResourceException("Email already exists: " + requestDTO.getEmail());
        }

        // Map DTO to Entity
        Employee employee = mapToEntity(requestDTO);

        // Handle skill associations if provided
        if (requestDTO.getSkillIds() != null && !requestDTO.getSkillIds().isEmpty()) {
            Set<Skill> skills = new HashSet<>(skillRepository.findByIdIn(requestDTO.getSkillIds()));
            
            // Validate all skill IDs exist
            if (skills.size() != requestDTO.getSkillIds().size()) {
                throw new ResourceNotFoundException("One or more skill IDs not found");
            }
            
            // Associate skills with employee
            skills.forEach(employee::addSkill);
        }

        // Save to database
        Employee savedEmployee = employeeRepository.save(employee);

        // Map Entity to Response DTO
        return mapToResponseDTO(savedEmployee);
    }

    @Override
    @Transactional(readOnly = true)
    public EmployeeResponseDTO getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
        
        return mapToResponseDTO(employee);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeResponseDTO> getAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeResponseDTO updateEmployee(Long id, EmployeeRequestDTO requestDTO) {
        // Find existing employee
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));

        // Check if email changed and new email already exists
        if (!employee.getEmail().equals(requestDTO.getEmail()) && 
            employeeRepository.existsByEmail(requestDTO.getEmail())) {
            throw new DuplicateResourceException("Email already exists: " + requestDTO.getEmail());
        }

        // Update fields
        employee.setFirstName(requestDTO.getFirstName());
        employee.setLastName(requestDTO.getLastName());
        employee.setEmail(requestDTO.getEmail());
        employee.setDepartment(requestDTO.getDepartment());
        employee.setPosition(requestDTO.getPosition());

        // Update skills if provided
        if (requestDTO.getSkillIds() != null) {
            // Clear existing skills
            employee.getSkills().clear();
            
            // Add new skills
            if (!requestDTO.getSkillIds().isEmpty()) {
                Set<Skill> skills = new HashSet<>(skillRepository.findByIdIn(requestDTO.getSkillIds()));
                
                if (skills.size() != requestDTO.getSkillIds().size()) {
                    throw new ResourceNotFoundException("One or more skill IDs not found");
                }
                
                skills.forEach(employee::addSkill);
            }
        }

        // @Transactional will auto-save due to dirty checking
        Employee updatedEmployee = employeeRepository.save(employee);
        
        return mapToResponseDTO(updatedEmployee);
    }

    @Override
    public void deleteEmployee(Long id) {
        if (!employeeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Employee not found with id: " + id);
        }
        
        employeeRepository.deleteById(id);
    }

    @Override
    public EmployeeResponseDTO addSkillToEmployee(Long employeeId, Long skillId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + employeeId));
        
        Skill skill = skillRepository.findById(skillId)
                .orElseThrow(() -> new ResourceNotFoundException("Skill not found with id: " + skillId));

        // Check if employee already has this skill
        if (employee.getSkills().contains(skill)) {
            throw new DuplicateResourceException("Employee already has this skill");
        }

        employee.addSkill(skill);
        Employee updatedEmployee = employeeRepository.save(employee);
        
        return mapToResponseDTO(updatedEmployee);
    }

    @Override
    public EmployeeResponseDTO removeSkillFromEmployee(Long employeeId, Long skillId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + employeeId));
        
        Skill skill = skillRepository.findById(skillId)
                .orElseThrow(() -> new ResourceNotFoundException("Skill not found with id: " + skillId));

        if (!employee.getSkills().contains(skill)) {
            throw new ResourceNotFoundException("Employee does not have this skill");
        }

        employee.removeSkill(skill);
        Employee updatedEmployee = employeeRepository.save(employee);
        
        return mapToResponseDTO(updatedEmployee);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeResponseDTO> getEmployeesByDepartment(String department) {
        return employeeRepository.findByDepartment(department)
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeResponseDTO> searchEmployees(String searchTerm) {
        return employeeRepository.searchEmployees(searchTerm)
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    // ═══════════════════════════════════════════════════════════
    // MAPPING METHODS (DTO ↔ Entity conversion)
    // ═══════════════════════════════════════════════════════════

    private Employee mapToEntity(EmployeeRequestDTO dto) {
        Employee employee = new Employee();
        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setEmail(dto.getEmail());
        employee.setDepartment(dto.getDepartment());
        employee.setPosition(dto.getPosition());
        return employee;
    }

    private EmployeeResponseDTO mapToResponseDTO(Employee employee) {
        EmployeeResponseDTO dto = new EmployeeResponseDTO();
        dto.setId(employee.getId());
        dto.setFirstName(employee.getFirstName());
        dto.setLastName(employee.getLastName());
        dto.setEmail(employee.getEmail());
        dto.setDepartment(employee.getDepartment());
        dto.setPosition(employee.getPosition());
        dto.setCreatedAt(employee.getCreatedAt());
        dto.setUpdatedAt(employee.getUpdatedAt());
        
        // Map skills to SkillResponseDTO
        Set<SkillResponseDTO> skillDTOs = employee.getSkills().stream()
                .map(this::mapSkillToResponseDTO)
                .collect(Collectors.toSet());
        dto.setSkills(skillDTOs);
        
        return dto;
    }

    private SkillResponseDTO mapSkillToResponseDTO(Skill skill) {
        SkillResponseDTO dto = new SkillResponseDTO();
        dto.setId(skill.getId());
        dto.setSkillName(skill.getSkillName());
        dto.setDescription(skill.getDescription());
        dto.setCategory(skill.getCategory());
        dto.setCreatedAt(skill.getCreatedAt());
        dto.setUpdatedAt(skill.getUpdatedAt());
        return dto;
    }
}