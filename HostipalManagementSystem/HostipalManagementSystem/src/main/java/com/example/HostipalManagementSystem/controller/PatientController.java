package com.example.HostipalManagementSystem.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.HostipalManagementSystem.entity.Patient;
import com.example.HostipalManagementSystem.service.PatientService;

@CrossOrigin("*")
@RestController
@RequestMapping("/patient")
public class PatientController {
	@Autowired
    private PatientService patientservice;
	@PostMapping("/addpatient")
	public void addPatient(@RequestBody Patient patient)
	{
		patientservice.addPatient(patient);
	}
	@GetMapping("/getpatient")
	public List<Patient> getAllPatient()
	{
		return patientservice.getAllPatient();
	}
	@GetMapping("/getpatient/{id}")
	public Patient getbyId(@PathVariable long id)
	{
		return patientservice.getPatientByid(id);
	}
	@DeleteMapping("/deletepatient/{id}")
	public void deletebyid(@PathVariable long id)
	{
		patientservice.deleteById(id);
	}
	
	
}
