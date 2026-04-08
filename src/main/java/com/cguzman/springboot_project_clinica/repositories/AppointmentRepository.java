package com.cguzman.springboot_project_clinica.repositories;

import com.cguzman.springboot_project_clinica.entities.Appointment;
import com.cguzman.springboot_project_clinica.entities.Doctor;
import com.cguzman.springboot_project_clinica.entities.Patient;
import com.cguzman.springboot_project_clinica.enums.States;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentRepository extends CrudRepository<Appointment, Long> {
    List<Appointment> findByDoctor(Doctor dotor);
    List<Appointment> findByPatient(Patient patient);
    List<Appointment> findByState(States state);
    List<Appointment> findByPatientAndDateBetween(Patient patient, LocalDateTime start, LocalDateTime end);

    @Query("select count(a) from Appointment a where a.doctor = ?1")
    Integer cantidadCitas(Doctor doctor);

    @Query("select count(a) from Appointment a where a.doctor = ?1 and a.state = ?2")
    Integer cantidadCitasPorEstado(Doctor doctor, States state);
}
