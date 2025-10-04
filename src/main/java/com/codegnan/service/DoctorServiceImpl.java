package com.codegnan.service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codegnan.entity.Doctor;
import com.codegnan.exception.InvalidDoctorIdException;
import com.codegnan.repository.DoctorRepository;
@Service
public class DoctorServiceImpl implements DoctorService {
	private static final Logger log=LoggerFactory.getLogger(DoctorServiceImpl.class);
     @Autowired
     private DoctorRepository doctorRepository;
     
     /*
      * Hire a new Doctor.Purpose:add a doctor to the system and generate an Id.
      * @Param doctor->Doctor Object to save
      * #return Saved Doctor with auto-generated-Id
      */
     
	@Override
	public Doctor hireDate(Doctor doctor) {
		log.info("Starting process to hire a new Doctor{}",doctor.getName());
		Doctor savedDoctor=doctorRepository.save(doctor);
		log.info("Doctor hired sucessfully{}",savedDoctor.getId());
		return savedDoctor;
	}
 /*
  * Find a Doctor By Id: Purpose:retrive dovtor details safely:throws exception if not exists.
  * @Param Id->Doctor Id to fetch
  * @return doctor object if found
  * @Throws InvalidDoctorIdException if doctor Doesnot exists.
  */
	@Override
	public Doctor findDoctorById(int id) throws InvalidDoctorIdException {
		log.info("Attempting to retrive doctor with id:{}",id);
		Optional<Doctor> optDoctor=doctorRepository.findById(id);
		Doctor doctor=optDoctor.orElseThrow(()->new  InvalidDoctorIdException("Doctor with Id:"+id+"doesnot exists"));
		log.info("Doctor Retrival sucessful:{}", doctor.getName());
		return doctor;
	}
/*
 * List All Doctors
 * purpose:- provide a complete list of all register doctors.
 * @return list of all doctors if fouund.
 * @return [] list if doctors are not available.
 */
	@Override
	public List<Doctor> findAllDoctors() {
		log.info("Fetching List of all doctors");
			List<Doctor> doctors=doctorRepository.findAll();
			log.info("Total List of doctors retrived :{}"+doctors.size());
		
		return doctors;
	}
	/*
	 * Update doctor details.
	 * purpose:- modify existing doctor information safely.
	 * Step:1 -> validate that doctor exists.
	 * Step:2-> Update the fields .
	 * step:3-> save the updated details.
	 * @Param doctor-> doctor Object with Update data.
	 * @Return update Doctor Object.
	 * @Throws InvalidDoctorIdException if Doctor Id is valid.
	 */

	@Override
	public Doctor updateDoctor(Doctor doctor) throws InvalidDoctorIdException {
		log.info("initating updating for doctor Id:{}",doctor.getId());
		//validate existing
		Doctor existingDoctor=findDoctorById(doctor.getId());
		//Update fields
		existingDoctor.setName(doctor.getName());
		existingDoctor.setSpecialization(doctor.getSpecialization());
		existingDoctor.setExperience(doctor.getExperience());
		existingDoctor.setDegrees(doctor.getDegrees());
		existingDoctor.setSalary(doctor.getSalary());
		existingDoctor.setEmail(doctor.getEmail());
		
		Doctor updatedDoctor=doctorRepository.save(existingDoctor);
		log.info("doctor updated sucessfully: Id={}, Name={}",updatedDoctor.getId(),updatedDoctor.getName());
		return updatedDoctor;
	}

	@Override
	public Doctor deleteDoctor(int id) throws InvalidDoctorIdException {
		log.warn("Request Recived to delete Doctor With Id:{}"+id);
		Doctor doctor=findDoctorById(id);
		doctorRepository.deleteById(id);
		log.info("Doctor Deleted succesfully: ID={},Name={}",doctor.getId(),doctor.getName());
		return doctor;
	}

}
