package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Doctor;
import com.example.demo.service.DoctorService;

@RestController
public class DoctorController {
	@Autowired
	DoctorService ds;
	
	@PostMapping("/Doctor")
	public void addDoctor(@RequestBody Doctor d) {
		
		ds.addDoctor(d);
		System.out.println("Doctor is added");
		
	}
	
	@DeleteMapping("/Doctor/{doctorId}")
	public String deletDoctor(@PathVariable int doctorid) {
		
		ds.deletDoctor(doctorid);
		System.out.println("Doctor is deleted");
		return "";
	}
		@GetMapping("/Doctor/{doctorId}")
		public Doctor getDoctor(@PathVariable int doctorid) {
			Doctor dr =ds.getDoctor(doctorid);
			return dr;
			
			
		}
}
