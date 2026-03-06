package com.training.payload;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.training.model.Employee;

public record EmployeeResponseDTO(

		int id, String name, String gender, float performanceScore, double salaryPa, String email, long mobileNo,
		boolean isMarried, LocalDate dob, LocalDateTime joinedAt

) {

	public static EmployeeResponseDTO fromEmployee(Employee e) {
		return new EmployeeResponseDTO(e.getId(), e.getName(), String.valueOf(e.getGender()), e.getPerformanceScore(),
				e.getSalaryPa(), e.getEmail(), e.getMobileNo(), e.isMarried(), e.getDob(), e.getJoinedAt());
	}
}
