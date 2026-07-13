package com.capgemini.employeeskills.service;

import com.capgemini.employeeskills.dto.request.SkillRequestDTO;
import com.capgemini.employeeskills.dto.response.SkillResponseDTO;
import java.util.List;

public interface SkillService {
    
    SkillResponseDTO createSkill(SkillRequestDTO requestDTO);
    
    SkillResponseDTO getSkillById(Long id);
    
    List<SkillResponseDTO> getAllSkills();
    
    SkillResponseDTO updateSkill(Long id, SkillRequestDTO requestDTO);
    
    void deleteSkill(Long id);
    
    List<SkillResponseDTO> getSkillsByCategory(String category);
}