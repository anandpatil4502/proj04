package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Doctor;
import com.example.demo.repo.DoctorRepo;
@Service
public class DoctorServiceImpl implements DoctorService {
	@Autowired
	DoctorRepo dr;

	@Override
	public void addDoctor(Doctor d) {
		dr.save(d);
		// TODO Auto-generated method stub
	
	}

	@Override
	public void deletDoctor(int doctorId) {
		dr.deleteById(doctorId);
			 
		
	}

	@Override
	public Doctor getDoctor(int doctorId) {
		// TODO Auto-generated method stub
		Doctor Dr=dr.findById(doctorId).get();
		return Dr;
	}

}
