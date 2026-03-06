package com.training.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.training.payload.EmployeeRequestDTO;
import com.training.payload.EmployeeResponseDTO;
import com.training.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin("http://127.0.0.1:5500")
@RequestMapping("/employees")
public class EmpRestController {

	private final EmployeeService employeeService;

	public EmpRestController(EmployeeService employeeService) {
	        this.employeeService = employeeService;
	    }

	@GetMapping
	public ResponseEntity<List<EmployeeResponseDTO>> getAllEmployees(
			@RequestParam(value = "sortBy", defaultValue = "asc") String sortBy) {

		List<EmployeeResponseDTO> list = employeeService.getAllEmployees(sortBy);
		return ResponseEntity.ok(list);
	}

	@GetMapping("/{id}")
	public ResponseEntity<EmployeeResponseDTO> getEmpById(@PathVariable Integer id) {

		EmployeeResponseDTO dto = employeeService.getEmployeeById(id);
		return ResponseEntity.ok(dto);
	}

	@PostMapping
	public ResponseEntity<EmployeeResponseDTO> saveEmployee(@Valid @RequestBody EmployeeRequestDTO employeeRequest) {

		EmployeeResponseDTO saved = employeeService.saveEmployee(employeeRequest);
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}

	@PutMapping("/{id}")
	public ResponseEntity<EmployeeResponseDTO> updateEmp(@PathVariable Integer id,
			@Valid @RequestBody EmployeeRequestDTO employeeRequest) {

		EmployeeResponseDTO updated = employeeService.updateEmployee(id, employeeRequest.toEmployee());
		return ResponseEntity.ok(updated);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteEmp(@PathVariable Integer id) {
		employeeService.deleteEmployee(id);
		return ResponseEntity.noContent().build();
	}
}