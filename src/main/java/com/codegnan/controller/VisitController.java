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

import com.codegnan.entity.Visit;
import com.codegnan.exception.InvalidVisitIdException;
import com.codegnan.service.VisitService;

@RestController
@RequestMapping("/visits")
@CrossOrigin(origins="*",methods= {RequestMethod.GET,RequestMethod.POST,RequestMethod.PUT,RequestMethod.DELETE})
public class VisitController {
	
	@Autowired
	public  VisitService visitService;
	private static final Logger log=LoggerFactory.getLogger(VisitController.class);
	@GetMapping("")
	public ResponseEntity<List<Visit>> getAllVisits(){
		List<Visit> visits=visitService.findVisits();
		log.info("Total visits Retrived :{}",visits.size());
		return new ResponseEntity<>(visits,HttpStatus.OK);
		
	}
	@GetMapping("/{id}")
	public ResponseEntity <Visit>getVisitById(@PathVariable int id)throws InvalidVisitIdException{
		Visit visit=visitService.findVisitById(id);
		log.info("fetch visit by id{}",visit.getId());
		return new ResponseEntity<>(visit,HttpStatus.OK);
	}
	@PostMapping("")
	public ResponseEntity<Visit> saveVisit(@PathVariable Visit visit){
		Visit savedVisit=visitService.saveVisit(visit);
		log.info("new Visit Created with ID:{}",savedVisit.getId());
		return new ResponseEntity<>(savedVisit,HttpStatus.CREATED);
				
		
	}
	@PutMapping("/{id}")
	public ResponseEntity<Visit> editVisit(@PathVariable int id,@RequestBody Visit visit)throws InvalidVisitIdException{
		if(id!=visit.getId()) {
			throw new  InvalidVisitIdException("Visit Id Not Found : "+id);
			
		}
		Visit updatedVisit=visitService.editVisit(visit);
		log.info("Updated sucessfully with visit Id={},Patient ={},Doctor={}",updatedVisit.getId(),updatedVisit.getPatient().getName(),updatedVisit.getDoctor().getName());
		return new ResponseEntity<>(updatedVisit,HttpStatus.OK);
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<Visit> deleteVisit(@PathVariable int id)throws InvalidVisitIdException{
		log.warn("Request to delete visit ID={}"+id);
		Visit deleteVisit=visitService.deleteVisit(id);
		log.info("Deleted Visit Successfuly :Id={},Patient={},Dopctor={}",deleteVisit.getId(),deleteVisit.getPatient().getName(),deleteVisit.getDoctor().getName());
		return new ResponseEntity<>(deleteVisit,HttpStatus.OK);
	}
}
