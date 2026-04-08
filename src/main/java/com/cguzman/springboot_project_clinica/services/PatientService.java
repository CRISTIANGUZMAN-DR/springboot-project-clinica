package com.cguzman.springboot_project_clinica.services;

import com.cguzman.springboot_project_clinica.dtos.PatientDto;
import com.cguzman.springboot_project_clinica.entities.Patient;
import com.cguzman.springboot_project_clinica.repositories.AppointmentRepository;
import com.cguzman.springboot_project_clinica.repositories.DoctorRepository;
import com.cguzman.springboot_project_clinica.repositories.PatientRepository;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class PatientService {
    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Transactional(readOnly = true)
    public @Nullable List<PatientDto> findAll() {
        List<Patient> patientList = (List<Patient>) patientRepository.findAll();
        List<PatientDto> patientDtos = new ArrayList<>();
        patientList.forEach(patient -> {
            patientDtos.add(convertToDto(patient));
        });
        return patientDtos;
    }

    @Transactional(readOnly = true)
    public @Nullable PatientDto findById(Long id) {
        return patientRepository.findById(id)
                .map(this::convertToDto).
                orElseThrow();
    }

    @Transactional(readOnly = true)
    public @Nullable List<PatientDto> findByNameContaining(String name) {
        List<Patient> patientList = patientRepository.findByNameContaining(name);
        List<PatientDto> patientDtos = new ArrayList<>();
        patientList.forEach(patient -> {
            patientDtos.add(convertToDto(patient));
        });
        return patientDtos;
    }

    @Transactional
    public @Nullable PatientDto save(PatientDto patientDto) {
        Patient patient = patientRepository.save(convertToPatient(patientDto));
        return convertToDto(patient);
    }

    @Transactional
    public void delete(Long id) {
        Patient patient = patientRepository.findById(id).orElseThrow();
        patientRepository.delete(patient);
    }

    @Transactional
    public @Nullable PatientDto update(Long id, PatientDto patientDto) {
        Patient patient = patientRepository.save(convertToPatient(patientDto, id));
        return convertToDto(patient);
    }

    public PatientDto convertToDto(Patient patient){
        PatientDto patientDto = new PatientDto();
        patientDto.setId(patient.getId());
        patientDto.setName(patient.getName());
        patientDto.setGender(patient.getGender());
        patientDto.setActive(patient.getActive());
        return patientDto;
    }

    public Patient convertToPatient(PatientDto patientDto){
        Patient patient = new Patient();
        patient.setName(patientDto.getName());
        patient.setGender(patientDto.getGender());
        patient.setActive(patientDto.getActive());
        return patient;
    }

    public Patient convertToPatient(PatientDto patientDto, Long id){
        Patient patient = patientRepository.findById(id).orElseThrow();
        patient.setName(patientDto.getName());
        patient.setGender(patientDto.getGender());
        patient.setActive(patientDto.getActive());
        return patient;
    }

    @Transactional
    public void active(Long id, Boolean active) {
        Patient patient = patientRepository.findById(id).orElseThrow();
        patient.setActive(active);
        patientRepository.save(patient);
    }
}
