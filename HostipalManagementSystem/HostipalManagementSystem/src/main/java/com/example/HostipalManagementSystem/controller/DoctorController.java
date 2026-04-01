package com.example.HostipalManagementSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.HostipalManagementSystem.entity.Doctor;
import com.example.HostipalManagementSystem.service.DoctorService;

@CrossOrigin("*")
@RestController
@RequestMapping("/doctor")
public class DoctorController {
	@Autowired
    private DoctorService doctorservice;
	@PostMapping("/add")
	public void adddoctor(@RequestBody Doctor doctor)
	{
		doctorservice.adddoctor(doctor);
	}
	@GetMapping("/get")
	public List<Doctor> getAllDoctor()
	{
		return doctorservice.getallDoctor();
	}
	@GetMapping("/get/{id}")
	public  Doctor getbyId(@PathVariable long id)
	{
		return doctorservice.getByid(id);
	}
	@DeleteMapping("/delete/{id}")
	public void deletebyid(@PathVariable long id)
	{
		doctorservice.deleteByid(id);
	}
	@PutMapping("update/{id}")
	public void update(@PathVariable long id,@RequestBody Doctor doctor)
	{
		doctorservice.update(id,doctor);
	}
	
}
