package com.example.HostipalManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.HostipalManagementSystem.entity.Patient;

public interface PatientRepo extends JpaRepository<Patient,Long>{

}
