package com.training.payload;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.training.model.Employee;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record EmployeeRequestDTO(

		@NotBlank(message = "Name must not be blank") String name,

		@Pattern(regexp = "M|F|O", message = "Gender must be M,F or O") String gender,

		@PositiveOrZero(message = "Performance score must be non-negative") float performanceScore,

		@Positive(message = "Salary must be positive") double salaryPa,

		@Email(message = "Invalid email format") String email,

		@NotBlank(message = "Password required") @Size(min = 6, message = "Password must be at least 6 chars") String password,

		@Positive(message = "Mobile number must be positive") long mobileNo,

		boolean isMarried,

		@NotNull(message = "Date of birth required") LocalDate dob,

		LocalDateTime joinedAt

) {

	public Employee toEmployee() {
		Employee e = new Employee();
		e.setName(this.name());
		e.setGender(this.gender().charAt(0));
		e.setPerformanceScore(this.performanceScore());
		e.setSalaryPa(this.salaryPa());
		e.setEmail(this.email());
		e.setPassword(this.password());
		e.setMobileNo(this.mobileNo());
		e.setMarried(this.isMarried());
		e.setDob(this.dob());
		e.setJoinedAt(this.joinedAt());
		return e;
	}
}
