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

import com.codegnan.HmsHospatalManagementSystemApplication;
import com.codegnan.entity.Doctor;
import com.codegnan.entity.Patient;
import com.codegnan.entity.Visit;
import com.codegnan.exception.InvalidDoctorIdException;
import com.codegnan.exception.InvalidPatientIdException;
import com.codegnan.service.PatientService;
import com.codegnan.service.VisitService;

@RestController
@RequestMapping("/patients")
@CrossOrigin(origins="*",methods= {RequestMethod.GET,RequestMethod.POST,RequestMethod.PUT,RequestMethod.DELETE})
public class PatientController {

    
	@Autowired
	public  PatientService patientService;
	@Autowired
	public  VisitService visitService;
	private static final Logger log=LoggerFactory.getLogger(PatientController.class);

	
	@GetMapping("")
	public ResponseEntity <List<Patient>> getAllPatients(){
		List<Patient> patients=patientService.findAllPatients();
		log.info("Total patients Retrived:{}",patients.size());
		return new ResponseEntity<>(patients, HttpStatus.OK);
	}
	@GetMapping("/{id}")
	public ResponseEntity<Patient>getPatientById(@PathVariable int id)throws InvalidPatientIdException{
		Patient patients=patientService.findPatientById(id);
		log.info("Patient Found: ID={},NAME={}",patients.getId(),patients.getName());
		return new ResponseEntity<>(patients,HttpStatus.OK);
	}
    @GetMapping("/{id}/visits")
    public ResponseEntity <List<Visit>>getVisitsByPatient(@PathVariable int id)throws InvalidPatientIdException{
    	Patient patient=patientService.findPatientById(id);
    	List<Visit> visits=visitService.findVisitsByPatient(patient);
    	log.info("Total Visits retrived for patient ID={}:{}",patient.getId(),patient.getName(),visits.size());
    	return new ResponseEntity <>(visits,HttpStatus.OK);
    }
    @PostMapping("")
    public ResponseEntity<Patient> addNewPatient(@RequestBody Patient patient){
    	Patient savedPatient=patientService.savePatient(patient);
    	log.info("Doctor Created succesfully : ID={},Name={}",savedPatient.getId(),savedPatient.getName());
    			return new ResponseEntity<>(savedPatient,HttpStatus.CREATED);
    	
    			
    }
    @PutMapping("/{id}")
    public ResponseEntity<Patient> editPatient(@PathVariable int id,@RequestBody Patient patient)throws InvalidPatientIdException{
    		if(id!=patient.getId()) {
    			throw new  InvalidPatientIdException("Patient Not found with id "+id);
    			
    		}
    		Patient  updatedPatient=patientService.updatePatient(patient);
    		return new ResponseEntity<>(updatedPatient,HttpStatus.OK);
    	}
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Patient>deletePatient(@PathVariable int id)throws InvalidPatientIdException{
    	log.warn("request to retrive Doctor with Id:{}"+id );
		Patient deletePatient=patientService.deletePatient(id);
		log.info("Doctor Ded;eted sucessfully :Name{}", deletePatient.getName());
		return ResponseEntity.ok(deletePatient);
    }
}
