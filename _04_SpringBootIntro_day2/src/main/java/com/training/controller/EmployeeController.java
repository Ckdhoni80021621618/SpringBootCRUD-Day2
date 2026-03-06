//package com.training.controller;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.training.model.Employee;
//
//@RestController
//@CrossOrigin(value = {"http://127.0.0.1:5500/"})
//@RequestMapping("/employee")
//public class EmployeeController {
//	
//	Map<Integer,Employee> employees=new HashMap<>();
//	
//	@GetMapping // http://localhost:8080/employee
//	public List<Employee> getAllEmployees()
//	{
//		return new ArrayList<Employee>(employees.values());
//	}
//	
//	@GetMapping("/{id}") // http://localhost:8080/employee/{id}
//	public Employee getEmpById(@PathVariable String id)
//	{
//		return employees.get(Integer.parseInt(id));
//	}
//	
//	@PostMapping
//	public Employee saveEmployee(@RequestBody Employee employee)
//	{
//		System.out.println(employee);
//		return employees.put(employee.getId(),employee);
//	}
//	
//	@PutMapping("/{id}")
//	public Employee updateEmp(@PathVariable Integer id,@RequestBody Employee emp)
//	{
////		employees.computeIfPresent(id,(i,e)->emp);
//		if (employees.containsKey(id)) {
//		    return employees.put(id, emp);
//		}
//		else
//		{
//			throw new RuntimeException("Employee Doesn't exist!");
//		}
//	}
//	
//	@DeleteMapping("/{id}")
//	public Integer deleteEmp(@PathVariable Integer id)
//	{
//		if (employees.containsKey(id)) {
//		     return employees.remove(id).getId();
//		}
//		else
//		{
//			throw new RuntimeException("Employee Doesn't exist!");
//		}
//	}
//	
//}
