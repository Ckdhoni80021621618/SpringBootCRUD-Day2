package com.training.service;

import java.util.List;

import com.training.model.Employee;
import com.training.payload.EmployeeRequestDTO;
import com.training.payload.EmployeeResponseDTO;

public interface EmployeeService {

    List<EmployeeResponseDTO> getAllEmployees(String sortBy);

    EmployeeResponseDTO getEmployeeById(Integer id);

    EmployeeResponseDTO saveEmployee(EmployeeRequestDTO dto);

    EmployeeResponseDTO updateEmployee(Integer id, Employee employee);

    void deleteEmployee(Integer id);
}