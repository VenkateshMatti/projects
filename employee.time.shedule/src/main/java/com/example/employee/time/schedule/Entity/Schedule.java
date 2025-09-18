package com.example.employee.time.schedule.Entity;

 

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
public class Schedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String task;

   
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    
    @Column(name = "tracker") 
    private String tracker;
   

	@ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;

    // Constructors
    public Schedule() {}

	public Schedule(Long id, String task, LocalDateTime startTime, LocalDateTime endTime, Employee employee,String tracker) {
		super();
		this.id = id;
		this.task = task;
		this.startTime = startTime;
		this.endTime = endTime;
		this.employee = employee;
		this.tracker = tracker;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTask() {
		return task;
	}

	public void setTask(String task) {
		this.task = task;
	}

	public LocalDateTime getStartTime() {
		return startTime;
	}

	public void setStartTime(LocalDateTime startTime) {
		this.startTime = startTime;
	}

	public LocalDateTime getEndTime() {
		return endTime;
	}

	public void setEndTime(LocalDateTime endTime) {
		this.endTime = endTime;
	}

	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}

	public String getTracker() {
		return tracker;
	}

	public void setTracker(String tracker) {
		this.tracker = tracker;
	}

	
	
}

   