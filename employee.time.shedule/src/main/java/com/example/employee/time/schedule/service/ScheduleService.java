package com.example.employee.time.schedule.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.employee.time.schedule.Entity.Employee;
import com.example.employee.time.schedule.Entity.Schedule;
import com.example.employee.time.schedule.repository.ScheduleRepository;

@Service
public class ScheduleService {
	@Autowired
    private ScheduleRepository scheduleRepository;

    public List<Schedule> getSchedulesByEmployee(Employee employee) {
        return scheduleRepository.findByEmployee(employee);
    }

    public void saveSchedule(Schedule schedule) {
        scheduleRepository.save(schedule);
    }

    public List<Schedule> getAllSchedules() {
        return scheduleRepository.findAll();
    }

    public void deleteSchedule(Long id) {
        scheduleRepository.deleteById(id);
    }
}
