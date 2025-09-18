package com.example.employee.time.schedule.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.employee.time.schedule.Entity.Employee;

public interface EmployeeRepository  extends JpaRepository<Employee, Long> {
	 Employee findByEmail(String email);
}
