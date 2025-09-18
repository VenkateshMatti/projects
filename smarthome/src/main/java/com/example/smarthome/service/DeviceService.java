package com.example.smarthome.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.smarthome.model.Device;
import com.example.smarthome.repository.DeviceRepository;

@Service
public class DeviceService {
	@Autowired
    private DeviceRepository deviceRepository;

	public List<Device> getAllDevicesByUser(Long userId) {
	    return deviceRepository.findByUserId(userId);
	}

	public List<Device> getDevicesByRoomAndUser(String room, Long userId) {
	    return deviceRepository.findByRoomIgnoreCaseAndUserId(room, userId);
	}

    public boolean toggleDeviceStatus(Long id) {
        Device device = deviceRepository.findById(id).orElse(null);
        if (device != null) {
            device.setStatus(!device.isStatus());
            deviceRepository.save(device);
            return device.isStatus();
        }
        return false;
    }
    public Device saveDevice(Device device) {
        return deviceRepository.save(device);
    }

    public Device findById(Long id) {
        return deviceRepository.findById(id).orElse(null);
    }

    public void deleteById(Long id) {
        deviceRepository.deleteById(id);
    }
}
