package com.example.HostipalManagementSystem.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Appointment {
      @Id
      @GeneratedValue(strategy=GenerationType.IDENTITY)
      private long id;
      private String appointmentDate;
      @ManyToOne
      @JoinColumn(name="patient_id")
      private Patient patient;
      @ManyToOne
      @JoinColumn(name="doctor_id")
      private Doctor doctor;
      private String status;
	  public long getId() {
		  return id;
	  }
	  public void setId(long id) {
		  this.id = id;
	  }
	  public String getAppointmentDate() {
		  return appointmentDate;
	  }
	  public String getStatus() {
		return status;
	}
	  public void setStatus(String status) {
		  this.status = status;
	  }
	  public void setAppointmentDate(String appointmentDate) {
		  this.appointmentDate = appointmentDate;
	  }
	  public Patient getPatient() {
		  return patient;
	  }
	  public void setPatient(Patient patient) {
		  this.patient = patient;
	  }
	  public Doctor getDoctor() {
		  return doctor;
	  }
	  public void setDoctor(Doctor doctor) {
		  this.doctor = doctor;
	  }
	  
      
}
