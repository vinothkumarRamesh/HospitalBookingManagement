package com.example.HostipalManagementSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.HostipalManagementSystem.entity.Patient;
import com.example.HostipalManagementSystem.repository.PatientRepo;

@Service
public class PatientService {
	@Autowired
     private PatientRepo patientrepo;
     public Patient addPatient(Patient patient)
     {
    	 return patientrepo.save(patient);
     }
     public List<Patient> getAllPatient()
     {
    	 return patientrepo.findAll();
     }
     public Patient getPatientByid(long id)
     {
    	 return patientrepo.findById(id).orElse(null);
     }
     public void deleteById(long id)
     {
    	 patientrepo.deleteById(id);
     }
     public void update(Patient patient)
     {
    	 
     }
}
