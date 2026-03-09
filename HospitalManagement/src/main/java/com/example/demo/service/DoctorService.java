package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Doctor;

public interface DoctorService {
	
	void addDoctor(Doctor d);
	void deletDoctor(int doctorid);
	Doctor getDoctor(int doctorid);

}
