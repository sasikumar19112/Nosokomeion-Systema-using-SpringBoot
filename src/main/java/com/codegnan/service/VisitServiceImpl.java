package com.codegnan.service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codegnan.entity.Doctor;
import com.codegnan.entity.Patient;
import com.codegnan.entity.Visit;
import com.codegnan.exception.InvalidVisitIdException;
import com.codegnan.repository.VisitRepository;
@Service
public class VisitServiceImpl implements VisitService{
	private static final Logger log=LoggerFactory.getLogger(VisitServiceImpl.class);
    @Autowired
    private VisitRepository visitRepository;
	@Override
	public Visit saveVisit(Visit visit) {
		log.info("recording new Visit: Patient={}",visit.getPatient(),visit.getDoctor());
		Visit savedVisit=visitRepository.save(visit);
		log.info("visit records sucessfully:ID{}",savedVisit.getId());
		return savedVisit;
	}
/*
 * Retrive visits by patient.
 * Get all visits for a specific patient.
 */
	@Override
	public List<Visit> findVisitsByPatient(Patient patient) {
	log.info("Fectching visits for patient :{}",patient.getName());
	List<Visit> visits=visitRepository.findAllByPatient(patient);
	log.info("Total vivits retrived for a patient {} : {}",patient.getName(),visits.size());
		return visits;
	}
/*
 * Retrive visits by doctor.get all visits handled by a specific doctor.
 */
	@Override
	public List<Visit> findVisitsByDoctor(Doctor doctor) {
		log.info("Fetching visits for a doctor:{}",doctor.getName());
		List<Visit> visits=visitRepository.findAllByDoctor(doctor);
		log.info("Total visits retrived for a Doctor{}:{}",doctor.getName(),visits.size());
		return visits;
	}

	@Override
	public List<Visit> findVisits() {
		log.info("Fetching all visits from database");
		List<Visit>visits=visitRepository.findAll();
		log.info("Total visit retrived{}",visits.size());
		return visits;
	}

	@Override
	public Visit findVisitById(int id) throws InvalidVisitIdException {
		log.info("Upadating visits with Id:{}",id);
		Optional<Visit>optVisit=visitRepository.findById(id);
		Visit visit=optVisit.orElseThrow(()->new InvalidVisitIdException("Visit Id"+id+"is invalid"));
		log.info("visit found: ID={},Patient={},Doctor={}",visit.getId(),visit.getPatient().getName(),visit.getDoctor().getName());
		
		return visit;
	}

	@Override
	public Visit editVisit(Visit visit) throws InvalidVisitIdException {
		log.info("Updating visit with Id:{}",visit.getId());
		Visit existingVisit=findVisitById(visit.getId());
		existingVisit.setPatient(visit.getPatient());
		existingVisit.setDoctor(visit.getDoctor());
		Visit updatedVisit=visitRepository.save(existingVisit);
		log.info("Visit updated sucessfully:ID{},patient{},Doctor{}",updatedVisit.getId(),updatedVisit.getPatient().getName(),
				updatedVisit.getDoctor().getName());
		
		return updatedVisit;
	}

	@Override
	public Visit deleteVisit(int id) throws InvalidVisitIdException {
		log.warn("Request to delete visit with Id:{}",id);
		Visit visit=findVisitById(id);
		visitRepository.deleteById(id);
		log.info("visit deleted successfully.Id={},patient={},Doctor={}",visit.getId(),visit.getPatient().getName(),visit.getDoctor().getName());
		
		return visit;
	}


}
