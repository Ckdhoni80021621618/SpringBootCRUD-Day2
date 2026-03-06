package com.training.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.training.exception.ResourceNotFoundException;
import com.training.model.Employee;
import com.training.payload.EmployeeRequestDTO;
import com.training.payload.EmployeeResponseDTO;
import com.training.repository.EmployeeRepository;
import com.training.service.EmployeeService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public List<EmployeeResponseDTO> getAllEmployees(String sortBy) {
        log.info("getAllEmployees called with sortBy={}", sortBy);

        List<EmployeeResponseDTO> list = 
            employeeRepository.findAll().stream()
                .map(EmployeeResponseDTO::fromEmployee)
                .toList();

        log.info("getAllEmployees returned {} employees", list.size());
        return list;
    }

    public EmployeeResponseDTO saveEmployee(EmployeeRequestDTO dto) {
        log.info("saveEmployee called for email={}", dto.email());

        Employee emp = dto.toEmployee();
        log.debug("saveEmployee mapping to entity: {}", emp);

        Employee saved = employeeRepository.save(emp);
        log.info("saveEmployee completed with id={}", saved.getId());

        return EmployeeResponseDTO.fromEmployee(saved);
    }

    public EmployeeResponseDTO getEmployeeById(Integer id) {
        log.info("getEmployeeById called for id={}", id);

        Employee emp = employeeRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Employee not found for id={}", id);
                    return new ResourceNotFoundException("Employee not found");
                });

        log.info("getEmployeeById found employee name={}", emp.getName());
        return EmployeeResponseDTO.fromEmployee(emp);
    }

    @Override
    public EmployeeResponseDTO updateEmployee(Integer id, Employee employee) {
        log.info("updateEmployee called for id={}", id);

        if (!employeeRepository.existsById(id)) {
            log.warn("updateEmployee failed: no employee exists with id={}", id);
            throw new RuntimeException("Employee doesn't exist");
        }

        employee.setId(id);
        log.debug("updateEmployee updating employee: {}", employee);

        Employee updated = employeeRepository.save(employee);
        log.info("updateEmployee successful for id={}", id);

        return EmployeeResponseDTO.fromEmployee(updated);
    }

    @Override
    public void deleteEmployee(Integer id) {
        log.info("deleteEmployee called for id={}", id);

        if (!employeeRepository.existsById(id)) {
            log.warn("deleteEmployee failed: no employee exists with id={}", id);
            throw new RuntimeException("Employee doesn't exist");
        }

        employeeRepository.deleteById(id);
        log.info("deleteEmployee successful for id={}", id);
    }
}