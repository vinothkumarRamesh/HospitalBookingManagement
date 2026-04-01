package com.example.HostipalManagementSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.HostipalManagementSystem.entity.Doctor;
import com.example.HostipalManagementSystem.repository.DoctorRepo;

@Service
public class DoctorService {
    @Autowired
    private DoctorRepo doctorrepo;
    public Doctor adddoctor(Doctor doctor)
    {
    	return doctorrepo.save(doctor);
    }
    public List<Doctor> getallDoctor()
    {
    	return doctorrepo.findAll();
    }
    public Doctor getByid(long id)
    {
    	return doctorrepo.findById(id).orElse(null);
    }
    public void deleteByid(long id)
    {
        doctorrepo.deleteById(id);
    }
	public Doctor update(long id, Doctor doctor) {
		// TODO Auto-generated method stub
		Doctor doctor1=getByid(id);
		doctor1.setName(doctor.getName());
		doctor1.setSpecialization(doctor.getSpecialization());
		return doctorrepo.save(doctor);
	}
}
