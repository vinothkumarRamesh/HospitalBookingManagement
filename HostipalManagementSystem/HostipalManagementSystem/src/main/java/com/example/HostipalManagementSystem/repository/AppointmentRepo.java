package com.example.HostipalManagementSystem.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.HostipalManagementSystem.entity.Appointment;
public interface AppointmentRepo extends JpaRepository<Appointment,Long>{
     
}
