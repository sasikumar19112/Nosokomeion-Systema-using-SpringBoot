package com.codegnan.service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codegnan.entity.Patient;
import com.codegnan.exception.InvalidPatientIdException;
import com.codegnan.repository.PatientRepository;
@Service
public class PatientServiceImpl implements PatientService {
	private static final Logger log=LoggerFactory.getLogger(PatientServiceImpl.class);
    @Autowired
    private PatientRepository patientRepository;
	@Override
	public Patient savePatient(Patient patient) {
		log.info("Register new patient{}",patient.getName());
		Patient savedPatient= patientRepository.save(patient);
		log.info("Patient Registeration sucessful.Id:{}",savedPatient.getId());
		return savedPatient;
	}

	@Override
	public Patient findPatientById(int id) throws InvalidPatientIdException {
		log.info("Lokking for Patient with ID:{}",id);
		Optional<Patient> optPatient=patientRepository.findById(id);
		Patient patient=optPatient.orElseThrow(()->new InvalidPatientIdException("Patient with Id:"+id+"Does not exist"));
		log.info("Fetch patient with id successfull{}",patient.getId());
		return patient;
	}

	@Override
	public List<Patient> findAllPatients() {
		log.info("Fetching all patients from database");
		List<Patient>patients=patientRepository.findAll();
		log.info("Total patient retrived{}",patients.size());
		return patients;
	}

	@Override
	public Patient updatePatient(Patient patient)throws InvalidPatientIdException  {
		log.info("Upadating patient with Id:{}",patient.getId());
		Patient existingPatient=findPatientById(patient.getId());
		existingPatient.setName(patient.getName());
		existingPatient.setAge(patient.getAge());
		existingPatient.setGender(patient.getGender());
		existingPatient.setMobile(patient.getMobile());
		existingPatient.setEmail(patient.getEmail());
		Patient updatedPatient=patientRepository.save(existingPatient);
		log.info("patient updated sucessfully:ID={},NAME={}",updatedPatient.getId(),updatedPatient.getName());
		
		
		
		return updatedPatient;
	}

	@Override
	public Patient deletePatient(int id) throws InvalidPatientIdException {
		log.warn("request to delete patient with id {}",id);
		Patient patient=findPatientById(id);
		patientRepository.deleteById(id);
		log.info("patient deleted sucessfully ID={},NAME={}",patient.getId(),patient.getName());
		return patient;
	}

}
