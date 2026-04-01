package com.example.HostipalManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.HostipalManagementSystem.entity.Doctor;

public interface DoctorRepo extends JpaRepository<Doctor,Long> {

}
