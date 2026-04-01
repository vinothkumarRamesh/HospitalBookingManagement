package com.example.HostipalManagementSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.HostipalManagementSystem.entity.Appointment;
import com.example.HostipalManagementSystem.service.AppointmentService;
@CrossOrigin("*")
@RestController
@RequestMapping("/appointment")
public class AppointmentController {
     @Autowired
     private AppointmentService appointmentservice;
     
     @PostMapping("/book")
     public void store(@RequestParam long patientId,@RequestParam long doctorId,@RequestBody Appointment appointment)
     {
    	appointmentservice.book(patientId,doctorId, appointment);
     }
     
     @GetMapping("/get")
     public List<Appointment> getAllAppoint()
     {
    	 return appointmentservice.getAll();
     }
}
