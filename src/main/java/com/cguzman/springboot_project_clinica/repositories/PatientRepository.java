package com.cguzman.springboot_project_clinica.repositories;

import com.cguzman.springboot_project_clinica.entities.Patient;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface PatientRepository extends CrudRepository<Patient, Long> {
    List<Patient> findByNameContaining(String name);
}
