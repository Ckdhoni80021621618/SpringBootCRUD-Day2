package com.training.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.training.model.Employee;

@RestController // @ResponseBody + @Controller
@CrossOrigin(value = {"http://127.0.0.1:5500/"})
public class MainController {
	// REST -> Representational State Transfer
	@GetMapping("/")
	public String index()
	{
		return "Server is Up and Running!";
	}
	
	@GetMapping("/friends")
	public String[] fr()
	{
		return new String[] {"Raushan","Priyanshi","ishu"};
	}
	
	@GetMapping("/getEmp")
	public Employee getEmp()
	{
		return new Employee(8861, "Aman Tiwari", 'M', 9.9f, 7.7f, "amantiwari8861@gmail.com", "1234", 9891062743L, false, LocalDate.now(), LocalDateTime.now());
	}
}
