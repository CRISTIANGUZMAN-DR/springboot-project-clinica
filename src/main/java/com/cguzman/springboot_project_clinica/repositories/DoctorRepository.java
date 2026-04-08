package com.cguzman.springboot_project_clinica.repositories;

import com.cguzman.springboot_project_clinica.entities.Doctor;
import com.cguzman.springboot_project_clinica.enums.States;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface DoctorRepository extends CrudRepository<Doctor, Long> {
    List<Doctor> findBySpecialtyName(String specialty);
    List<Doctor> findByNameContaining(String name);
    List<Doctor> findByAvailable(Boolean available);

    @Query("select count(a) from Appointment a where a.doctor = ?1")
    Integer cantidadCitas(Doctor doctor);

    @Query("select count(a) from Appointment a where a.doctor = ?1 and a.state = ?2")
    Integer cantidadCitasPorEstado(Doctor doctor, States state);
}
