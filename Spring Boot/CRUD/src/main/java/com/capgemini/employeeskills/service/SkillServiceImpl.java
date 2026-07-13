package com.capgemini.employeeskills.service;

import com.capgemini.employeeskills.dto.request.SkillRequestDTO;
import com.capgemini.employeeskills.dto.response.SkillResponseDTO;
import com.capgemini.employeeskills.exception.DuplicateResourceException;
import com.capgemini.employeeskills.exception.ResourceNotFoundException;
import com.capgemini.employeeskills.model.Skill;
import com.capgemini.employeeskills.repository.SkillRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class SkillServiceImpl implements SkillService {

    private final SkillRepository skillRepository;

    public SkillServiceImpl(SkillRepository skillRepository) {
        this.skillRepository = skillRepository;
    }

    @Override
    public SkillResponseDTO createSkill(SkillRequestDTO requestDTO) {
        // Business validation
        if (skillRepository.existsBySkillName(requestDTO.getSkillName())) {
            throw new DuplicateResourceException("Skill already exists: " + requestDTO.getSkillName());
        }

        Skill skill = mapToEntity(requestDTO);
        Skill savedSkill = skillRepository.save(skill);
        
        return mapToResponseDTO(savedSkill);
    }

    @Override
    @Transactional(readOnly = true)
    public SkillResponseDTO getSkillById(Long id) {
        Skill skill = skillRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Skill not found with id: " + id));
        
        return mapToResponseDTO(skill);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SkillResponseDTO> getAllSkills() {
        return skillRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public SkillResponseDTO updateSkill(Long id, SkillRequestDTO requestDTO) {
        Skill skill = skillRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Skill not found with id: " + id));

        // Check if skill name changed and new name already exists
        if (!skill.getSkillName().equals(requestDTO.getSkillName()) && 
            skillRepository.existsBySkillName(requestDTO.getSkillName())) {
            throw new DuplicateResourceException("Skill already exists: " + requestDTO.getSkillName());
        }

        skill.setSkillName(requestDTO.getSkillName());
        skill.setDescription(requestDTO.getDescription());
        skill.setCategory(requestDTO.getCategory());

        Skill updatedSkill = skillRepository.save(skill);
        
        return mapToResponseDTO(updatedSkill);
    }

    @Override
    public void deleteSkill(Long id) {
        if (!skillRepository.existsById(id)) {
            throw new ResourceNotFoundException("Skill not found with id: " + id);
        }
        
        skillRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SkillResponseDTO> getSkillsByCategory(String category) {
        return skillRepository.findByCategory(category)
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    // ═══════════════════════════════════════════════════════════
    // MAPPING METHODS
    // ═══════════════════════════════════════════════════════════

    private Skill mapToEntity(SkillRequestDTO dto) {
        Skill skill = new Skill();
        skill.setSkillName(dto.getSkillName());
        skill.setDescription(dto.getDescription());
        skill.setCategory(dto.getCategory());
        return skill;
    }

    private SkillResponseDTO mapToResponseDTO(Skill skill) {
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