package com.cguzman.springboot_project_clinica.repositories;

import com.cguzman.springboot_project_clinica.entities.Specialty;
import org.springframework.data.repository.CrudRepository;

public interface SpecialtyRepository extends CrudRepository<Specialty, Long> {

}
