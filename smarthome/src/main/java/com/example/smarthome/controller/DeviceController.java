/*package com.example.smarthome.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.smarthome.model.Device;
import com.example.smarthome.service.DeviceService;

@RestController
@RequestMapping("/api/devices")
public class DeviceController {

	 @Autowired
	    private DeviceService deviceService;

	    @GetMapping
	    public List<Device> getAllDevices() {
	        return deviceService.getAllDevices();
	    }

	    @PostMapping("/toggle/{id}")
	    public ResponseEntity<String> toggleDevice(@PathVariable Long id) {
	        boolean status = deviceService.toggleDeviceStatus(id);
	        return ResponseEntity.ok("Device is now " + (status ? "ON" : "OFF"));
	    }
}*/
