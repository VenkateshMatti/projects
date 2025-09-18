package com.example.employee.time.schedule.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.employee.time.schedule.Entity.Employee;
import com.example.employee.time.schedule.Entity.Schedule;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
    List<Schedule> findByEmployee(Employee employee);
}