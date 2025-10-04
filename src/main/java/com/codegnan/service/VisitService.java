package com.codegnan.service;

import java.util.List;

import com.codegnan.entity.Doctor;
import com.codegnan.entity.Patient;
import com.codegnan.entity.Visit;
import com.codegnan.exception.InvalidVisitIdException;

public interface VisitService {
	public Visit saveVisit(Visit visit);
	public List<Visit> findVisitsByPatient(Patient patient);
	public List<Visit> findVisitsByDoctor(Doctor doctor);
	public List<Visit> findVisits();
	public Visit findVisitById(int id)throws InvalidVisitIdException;
	public Visit editVisit(Visit visit)throws InvalidVisitIdException;
	public Visit deleteVisit(int id)throws InvalidVisitIdException;

}
