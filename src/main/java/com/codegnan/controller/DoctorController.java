package com.codegnan.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.codegnan.entity.Doctor;
import com.codegnan.entity.Visit;
import com.codegnan.exception.InvalidDoctorIdException;
import com.codegnan.service.DoctorService;
import com.codegnan.service.VisitService;

@RestController
@RequestMapping("/doctors")
@CrossOrigin(origins="*",methods= {RequestMethod.GET,RequestMethod.POST,RequestMethod.PUT,RequestMethod.DELETE})
public class DoctorController {
	@Autowired
	public  DoctorService doctorService;
	@Autowired
	public  VisitService visitService;
	private static final Logger log=LoggerFactory.getLogger(DoctorController.class);
   @GetMapping("")
   public ResponseEntity<List<Doctor>> getAllDoctors(){
	   List<Doctor> doctors=doctorService.findAllDoctors();
	   log.info("Successfully retrived{} doctors",doctors.size());
	   return ResponseEntity.ok(doctors);
   }
	@GetMapping("/id")
	public ResponseEntity<Doctor> getDoctorById(@PathVariable int id)throws InvalidDoctorIdException{
		Doctor doctor=doctorService.findDoctorById(id);
		log.info("Doctor found : ID={},Name={}",doctor.getId(),doctor.getName());
		return ResponseEntity.ok(doctor);
		
	}
	@GetMapping("/{id}/visits")
	public ResponseEntity<List<Visit>> getVisitsByDoctor(@PathVariable int id)throws InvalidDoctorIdException{
		Doctor doctor=doctorService.findDoctorById(id);
		List<Visit> visits=visitService.findVisitsByDoctor(doctor);
		log.info("Total vivits retrived for doctor ID={}:{}",doctor.getId(),doctor.getName(),visits.size());
		return ResponseEntity.ok(visits);
	}
	@PostMapping("")
	public ResponseEntity<Doctor> saveDoctor(@RequestBody Doctor doctor){
		Doctor savedDoctor=doctorService.hireDate(doctor);
		log.info("Doctor Created succesfully : ID={},Name={}",savedDoctor.getId(),savedDoctor.getName());
		return ResponseEntity.status(HttpStatus.CREATED).body(savedDoctor);
		
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Doctor> updateDoctor(@PathVariable int id,@RequestBody Doctor doctor)throws InvalidDoctorIdException{
		log.info("updating Doctor with Id:{}",id);
		if(id!=doctor.getId()) {
			throw new  InvalidDoctorIdException("Doctor Not Found With Id :"+id);
			
		}
		Doctor updatedDoctor=doctorService.updateDoctor(doctor);
		log.info("Doctor updtaed successfully.ID{}"+updatedDoctor.getId());
		return ResponseEntity.ok(updatedDoctor);
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<Doctor> deleteDoctor(@PathVariable int id )throws InvalidDoctorIdException{
		log.warn("request to retrive Doctor with Id:{}"+id );
		Doctor deleteDoctor=doctorService.deleteDoctor(id);
		log.info("Doctor Ded;eted sucessfully :Name{}", deleteDoctor.getName());
		return ResponseEntity.ok(deleteDoctor);
	}
}
