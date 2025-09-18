 package com.example.smarthome.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.smarthome.model.Device;
import com.example.smarthome.model.Schedule;
import com.example.smarthome.model.User;
import com.example.smarthome.repository.UserRepository;
import com.example.smarthome.service.DeviceService;
import com.example.smarthome.service.ScheduleService;

import jakarta.servlet.http.HttpSession;

@Controller
public class WebController {
    @Autowired
    private DeviceService deviceService;

    @Autowired
    private ScheduleService scheduleService;

    @Autowired
    private UserRepository userRepository;

    @GetMapping({"/","/login"})
    public String login() {
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String username, @RequestParam String password,
                          Model model, HttpSession session) {
        User user = userRepository.findByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            session.setAttribute("loggedInUser", user);  // Save user in session

            model.addAttribute("devices", deviceService.getAllDevicesByUser(user.getId()));
            model.addAttribute("schedules", scheduleService.getAllSchedulesByUser(user.getId()));
            model.addAttribute("schedule", new Schedule());
            return "dashboard";
        } else {
            model.addAttribute("error", "Invalid credentials");
            return "login";
        }
    }


    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user, Model model) {
        if (user.getUsername().length() < 3) {
            model.addAttribute("error", "Username must be at least 3 characters");
            return "register";
        }
        if (!user.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            model.addAttribute("error", "Invalid email address");
            return "register";
        }
        if (user.getPassword().length() < 8) {
            model.addAttribute("error", "Password must be at least 8 characters");
            return "register";
        }
        if (userRepository.findByUsername(user.getUsername()) != null) {
            model.addAttribute("error", "Username already taken");
            return "register";
        }
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            model.addAttribute("error", "Email already registered");
            return "register";
        }
        
        user.setRole("USER");
        userRepository.save(user);
        return "redirect:/?success";
    }

    @PostMapping("/toggle-device")
    public String toggleDevice(@RequestParam Long deviceId, HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser");
        deviceService.toggleDeviceStatus(deviceId);
        model.addAttribute("devices", deviceService.getAllDevicesByUser(user.getId()));
        model.addAttribute("schedules", scheduleService.getAllSchedulesByUser(user.getId()));
        model.addAttribute("schedule", new Schedule());
        return "dashboard";
    }

    @PostMapping("/add-schedule")
    public String addSchedule(@ModelAttribute Schedule schedule, HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser");
        scheduleService.saveSchedule(schedule);
        model.addAttribute("devices", deviceService.getAllDevicesByUser(user.getId()));
        model.addAttribute("schedules", scheduleService.getAllSchedulesByUser(user.getId()));
        model.addAttribute("schedule", new Schedule());
        return "dashboard";
    }

    @GetMapping("/edit-schedule/{id}")
    public String editSchedule(@PathVariable Long id, HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser");
        Schedule schedule = scheduleService.findById(id);
        model.addAttribute("schedule", schedule);
        model.addAttribute("devices", deviceService.getAllDevicesByUser(user.getId()));
        model.addAttribute("schedules", scheduleService.getAllSchedulesByUser(user.getId()));
        return "dashboard";
    }

    @PostMapping("/delete-schedule/{id}")
    public String deleteSchedule(@PathVariable Long id, HttpSession session, Model model) {
        scheduleService.deleteById(id);
        User user = (User) session.getAttribute("loggedInUser");
        model.addAttribute("devices", deviceService.getAllDevicesByUser(user.getId()));
        model.addAttribute("schedules", scheduleService.getAllSchedulesByUser(user.getId()));
        model.addAttribute("schedule", new Schedule());
        return "dashboard";
    }

    @PostMapping("/save-schedule")
    public String saveSchedule(@ModelAttribute Schedule schedule, HttpSession session, RedirectAttributes redirectAttributes) {
        scheduleService.saveSchedule(schedule);
        redirectAttributes.addFlashAttribute("successMessage", "Schedule saved successfully!");
        return "redirect:/dashboard";
    }

    @GetMapping("/dashboard")
    public String showDashboard(@RequestParam(required = false) String room, Model model, HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null) return "redirect:/";  // Force login

        List<Device> devices;
        if (room != null && !room.isEmpty()) {
            devices = deviceService.getDevicesByRoomAndUser(room, user.getId());
        } else {
            devices = deviceService.getAllDevicesByUser(user.getId());
        }

        model.addAttribute("devices", devices);
        model.addAttribute("schedules", scheduleService.getAllSchedulesByUser(user.getId()));
        model.addAttribute("schedule", new Schedule());

         
        return "dashboard";
    }


    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/?logout=true";
    }
    
    @GetMapping("/add-device-form")
    public String showAddDeviceForm(Model model) {
        model.addAttribute("device", new Device());
        return "add-device-form";
    }

    @PostMapping("/add-device")
    public String saveNewDevice(@ModelAttribute Device device, HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user != null) {
            device.setUser(user);  // associate device with logged-in user
            deviceService.saveDevice(device);
        }
        return "redirect:/dashboard";
    }

}
