//package com.training.controller;
//
//import java.util.Collections;
//import java.util.List;
//import java.util.Map;
//import com.training.service.impl.EmployeeServiceImpl;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.training.model.Employee;
//import com.training.service.EmployeeService;
//
//@RestController
//@CrossOrigin("http://127.0.0.1:5500")
//@RequestMapping("/employee")
//public class EmployeeDBController {
//
//    private EmployeeService employeeService;
//
//    EmployeeDBController(EmployeeServiceImpl employeeServiceImpl) {
//        this.employeeService = employeeServiceImpl;
//    }
//
//    @GetMapping("/") // http://localhost:8080/employee
//    public List<Employee> getAllEmployees(@RequestParam("sortBy")String sortBy) {
//    	
//    	System.out.println("EmployeeDBController.getAllEmployees()");
//    	List<Employee> allEmployees = employeeService.getAllEmployees();
//    	if(sortBy.equals("asc"))
//    		Collections.sort(allEmployees,(e1,e2)->e1.getId()-e2.getId());
//    	else if(sortBy.equals("desc"))
//    		Collections.sort(allEmployees,(e1,e2)->e2.getId()-e1.getId());
//    	
//        return allEmployees;
//    }
//
//    @GetMapping("/{id}") // http://localhost:8080/employee/43567
//    public Employee getEmpById(@PathVariable Integer id) {
//        return employeeService.getEmployeeById(id);
//    }
//
//    @PostMapping
//    public Employee saveEmployee(@RequestBody Employee employee) {
//        return employeeService.saveEmployee(employee);
//    }
//
//    @PutMapping("/{id}")
//    public Employee updateEmp(@PathVariable Integer id,
//                              @RequestBody Employee emp) {
//        return employeeService.updateEmployee(id, emp);
//    }
//
//    @DeleteMapping("/{id}")
//    public void deleteEmp(@PathVariable Integer id) {
//        employeeService.deleteEmployee(id);
//    }
//    
//    
//    @PostMapping("/info")
//    public String saveInfo(@RequestBody Map<String,String> info)
//    {
//    	System.out.println(info);
//    	return "details saved!";
//    }
//    
//    
//    
//}