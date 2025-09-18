package com.example.smarthome.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.smarthome.model.Schedule;
import com.example.smarthome.repository.ScheduleRepository;

@Service
public class ScheduleService {
	 @Autowired
	    private ScheduleRepository scheduleRepository;
	 public List<Schedule> getAllSchedulesByUser(Long userId) {
		    List<Schedule> all = scheduleRepository.findAll();
		    return all.stream()
		              .filter(s -> s.getDevice().getUser().getId().equals(userId))
		              .toList();
		}

	    public Schedule saveSchedule(Schedule schedule) {
	        return scheduleRepository.save(schedule);
	    }
	    public Schedule findById(Long id) {
	        return scheduleRepository.findById(id).orElse(null);
	    }
	    public void deleteById(Long id) {
	        scheduleRepository.deleteById(id);
	    }

}
