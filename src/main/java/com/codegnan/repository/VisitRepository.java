package com.codegnan.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codegnan.entity.Doctor;
import com.codegnan.entity.Patient;
import com.codegnan.entity.Visit;
/*
 *  Custom Methods
 *  1.findAllPatient (Patient patient)
 *  finds all visit for a specific patient.
 *  spring Data Jpa automatically generates query from method name.
 *  
 *  2.findAllByDoctor(Doctor doctor)
 *  find All visits for a specific doctor.
 */


@Repository
public interface VisitRepository extends JpaRepository<Visit,Integer> {
          
	     // Custom Methods
	  public List<Visit> findAllByPatient(Patient patient);
	  
	  public List<Visit> findAllByDoctor(Doctor doctor);
}
