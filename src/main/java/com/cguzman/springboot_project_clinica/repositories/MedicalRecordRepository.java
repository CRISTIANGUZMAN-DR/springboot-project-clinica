package com.cguzman.springboot_project_clinica.repositories;

import com.cguzman.springboot_project_clinica.entities.MedicalRecord;
import com.cguzman.springboot_project_clinica.entities.Patient;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface MedicalRecordRepository extends CrudRepository<MedicalRecord,Long> {
    @Query("select m from MedicalRecord m JOIN m.appointment a JOIN a.patient p WHERE p.id = ?1")
    List<MedicalRecord> findByPatientId(Long idPatient);

    @Query("select sum(m.cost) from MedicalRecord m JOIN m.appointment.patient p where p.id = ?1")
    Double costForPatientId(Long idPatient);

    @Query("select m from MedicalRecord m where m.appointment.patient = ?1 order by m.createdAt desc")
    List<MedicalRecord> consultasPorPacienteOrdenadasDescendente(Patient patient);
}
