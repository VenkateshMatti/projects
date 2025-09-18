package com.example.smarthome.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.smarthome.model.Device;

public interface DeviceRepository  extends JpaRepository<Device, Long>{
	
	
	List<Device> findByUserId(Long userId);
	List<Device> findByRoomIgnoreCaseAndUserId(String room, Long userId);

}

