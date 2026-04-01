package com.example.HostipalManagementSystem.entity;

import jakarta.persistence.*;

@Entity 

public class Patient {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
     private long id;
     private String name;
     private int age;
     private String reason;
     public Patient()
     {
    	 
     }
     public Patient(String name,int age,String reason)
     {
    	 this.name=name;
    	 this.age=age;
    	 this.reason=reason;
     }
	 public long getId() {
		 return id;
	 }
	 public void setId(long id) {
		 this.id = id;
	 }
	 public String getName() {
		 return name;
	 }
	 public void setName(String name) {
		 this.name = name;
	 }
	 public int getAge() {
		 return age;
	 }
	 public void setAge(int age) {
		 this.age = age;
	 }
	 public String getReason() {
		 return reason;
	 }
	 public void setReason(String reason) {
		 this.reason = reason;
	 }
     
	

}
