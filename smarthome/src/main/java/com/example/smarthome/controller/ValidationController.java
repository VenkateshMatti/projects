package com.example.smarthome.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.smarthome.repository.UserRepository;

@RestController
@RequestMapping("/api/check")
public class ValidationController {
	 @Autowired
	    private UserRepository userRepository;

	    @GetMapping("/username")
	    public boolean checkUsername(@RequestParam String username) {
	        return userRepository.findByUsername(username) != null;
	    }

	    @GetMapping("/email")
	    public boolean checkEmail(@RequestParam String email) {
	        return userRepository.findByEmail(email).isPresent();
	    }
}
