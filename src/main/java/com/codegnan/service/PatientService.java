package com.codegnan.service;

import java.util.List;

import com.codegnan.entity.Patient;
import com.codegnan.exception.InvalidPatientIdException;

public interface PatientService {
	public Patient savePatient(Patient patient);
	public Patient findPatientById(int id)throws InvalidPatientIdException;
	public List<Patient>findAllPatients();
	public Patient updatePatient(Patient patient)throws InvalidPatientIdException ;
	public Patient deletePatient(int id) throws InvalidPatientIdException;

}
