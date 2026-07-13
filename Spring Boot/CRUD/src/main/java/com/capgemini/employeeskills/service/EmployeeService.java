package com.capgemini.employeeskills.service;

import com.capgemini.employeeskills.dto.request.EmployeeRequestDTO;
import com.capgemini.employeeskills.dto.response.EmployeeResponseDTO;
import java.util.List;

public interface EmployeeService {
    
    EmployeeResponseDTO createEmployee(EmployeeRequestDTO requestDTO);
    
    EmployeeResponseDTO getEmployeeById(Long id);
    
    List<EmployeeResponseDTO> getAllEmployees();
    
    EmployeeResponseDTO updateEmployee(Long id, EmployeeRequestDTO requestDTO);
    
    void deleteEmployee(Long id);
    
    EmployeeResponseDTO addSkillToEmployee(Long employeeId, Long skillId);
    
    EmployeeResponseDTO removeSkillFromEmployee(Long employeeId, Long skillId);
    
    List<EmployeeResponseDTO> getEmployeesByDepartment(String department);
    
    List<EmployeeResponseDTO> searchEmployees(String searchTerm);
}