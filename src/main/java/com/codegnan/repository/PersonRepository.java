package com.codegnan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codegnan.entity.Person;
/*
 * Because Doctor and patient inherit from person.
 * This repository can perform queries on person object.
 * But usually work with DectorRepository or patientrepo for type safty.
 */

@Repository
public interface PersonRepository extends JpaRepository<Person, Integer>{

}
