package com.example.HostipalManagementSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.HostipalManagementSystem.entity.Appointment;
import com.example.HostipalManagementSystem.entity.Doctor;
import com.example.HostipalManagementSystem.entity.Patient;
import com.example.HostipalManagementSystem.repository.AppointmentRepo;
import com.example.HostipalManagementSystem.repository.DoctorRepo;
import com.example.HostipalManagementSystem.repository.PatientRepo;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Service
public class AppointmentService {
     @Autowired
     private AppointmentRepo appointmentrepo;
     @Autowired
     private PatientRepo patientrepo;
     @Autowired
     private DoctorRepo doctorrepo;
     
     public Appointment book(long patientId,long doctorId,Appointment appointment )
     {
    	 Patient patient=patientrepo.findById(patientId).orElse(null);
    	 Doctor doctor=doctorrepo.findById(doctorId).orElse(null);
    	 appointment.setAppointmentDate(appointment.getAppointmentDate());
    	 appointment.setPatient(patient);
    	 appointment.setDoctor(doctor);
    	 appointment.setStatus("booked");
    	 return appointmentrepo.save(appointment);
    	 
     }
     public List<Appointment> getAll()
     {
    	 return appointmentrepo.findAll();
     }
}
