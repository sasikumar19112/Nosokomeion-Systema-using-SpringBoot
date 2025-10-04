package com.codegnan.service;

import java.util.List;

import com.codegnan.entity.Doctor;
import com.codegnan.exception.InvalidDoctorIdException;

public interface DoctorService {
	/*
	 * hire or register a new Doctor.
	 * @Param doctor-> doctor details to save.
	 * @Return saved doctor with generated Id.
	 * 
	 */
	public Doctor hireDate(Doctor doctor);
	/*
	 * Fetch a Doctor by id.
	 * @Param id ->Doctor Id.
	 * @Return Doctor object is found.
	 * @throws InvalidDoctorIdException if id is invalid.
	 */
	
	public Doctor findDoctorById(int id)throws InvalidDoctorIdException;
	/* 
	 * Get a List of all Doctors.
	 * @return list of doctors.
	 */
	
	public List<Doctor> findAllDoctors();
	
	/*
	 * Update Details of an exception Doctor.
	 * @Param Doctor->update Doctor object;
	 * @return update doctoe.
	 * @throws InvalidDoctorIdException if doctor doesn't exits.
	 * 
	 */
	public Doctor updateDoctor(Doctor doctor)throws InvalidDoctorIdException;
	
	/*
	 * Delete a Doctor By Id.
	 * @Parem Id->Doctor id to delete
	 * @return deleted doctoe object
	 * @throws InvalidExceptionif doctor doesnot exits.
	 
	 */
	public Doctor deleteDoctor(int id)throws InvalidDoctorIdException;

}
