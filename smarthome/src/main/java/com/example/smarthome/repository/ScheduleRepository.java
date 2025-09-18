package com.example.smarthome.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.smarthome.model.Schedule;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {

}
