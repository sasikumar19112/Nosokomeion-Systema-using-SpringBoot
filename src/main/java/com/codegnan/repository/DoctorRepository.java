package com.codegnan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codegnan.entity.Doctor;
/*
 * Responsoibilities 
 * 1.Provides Basic CRUD Operations (Create, Read, Update, Delete)
 * For Doctor entities Automatically because it extends Jpa Repository.
 * 2.no need to write Sql Queries for common operation.
 */

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Integer>{

}
