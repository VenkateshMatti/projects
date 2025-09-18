 package com.example.employee.time.schedule.Controller;

import com.example.employee.time.schedule.Entity.Employee;
import com.example.employee.time.schedule.Entity.Schedule;
import com.example.employee.time.schedule.repository.EmployeeRepository;
import com.example.employee.time.schedule.service.EmployeeService;
import com.example.employee.time.schedule.service.ScheduleService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private ScheduleService scheduleService;

    // List all employees
    @GetMapping
    public String listEmployees(Model model) {
        model.addAttribute("employees", employeeRepository.findAll());
        return "employee-list";  // thymeleaf template name
    }

    // Show add employee form
    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "employee-form";
    }

    // Save or update employee
    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute Employee employee) {
        employeeRepository.save(employee);
        return "redirect:/employees";
    }

    // View schedule of specific employee by email
    @GetMapping("/{email}/schedule")
    public String viewSchedule(@PathVariable String email, Model model) {
        Employee employee = employeeService.getByEmail(email);
        if (employee == null) {
            return "redirect:/employees?error=notfound";
        }
        List<Schedule> schedules = scheduleService.getSchedulesByEmployee(employee);
        model.addAttribute("employee", employee);
        model.addAttribute("schedules", schedules);
        model.addAttribute("schedule", new Schedule()); 
        return "schedule"; // thymeleaf template
    }

    // Add schedule to specific employee
    @PostMapping("/{email}/schedule")
    public String addSchedule(@PathVariable String email, @ModelAttribute Schedule schedule) {
        Employee employee = employeeService.getByEmail(email);
        if (employee == null) {
            return "redirect:/employees?error=notfound";
        }
        if (schedule.getTracker() == null || schedule.getTracker().isEmpty()) {
            schedule.setTracker("Pending");
        }
        schedule.setEmployee(employee);
        scheduleService.saveSchedule(schedule);
        return "redirect:/employees/" + email + "/schedule";
    }
}

