package com.cguzman.springboot_project_clinica.services;

import com.cguzman.springboot_project_clinica.dtos.DoctorDto;
import com.cguzman.springboot_project_clinica.entities.Doctor;
import com.cguzman.springboot_project_clinica.entities.Specialty;
import com.cguzman.springboot_project_clinica.enums.States;
import com.cguzman.springboot_project_clinica.repositories.AppointmentRepository;
import com.cguzman.springboot_project_clinica.repositories.DoctorRepository;
import com.cguzman.springboot_project_clinica.repositories.SpecialtyRepository;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
public class DoctorService {
    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private SpecialtyRepository specialtyRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Transactional(readOnly = true)
    public @Nullable List<DoctorDto> findAll() {
        List<Doctor> doctorList = (List<Doctor>) doctorRepository.findAll();
        List<DoctorDto> doctorDtos = new ArrayList<>();
        doctorList.forEach(doctor -> {
            doctorDtos.add(convertToDto(doctor));
        });
        return doctorDtos;
    }

    @Transactional(readOnly = true)
    public @Nullable DoctorDto findById(Long id) {
        return doctorRepository.findById(id)
                .map(this::convertToDto).
                orElseThrow();
    }

    @Transactional
    public @Nullable DoctorDto save(DoctorDto doctorDto) {
        Doctor doctor = doctorRepository.save(convertToDoctor(doctorDto));
        return convertToDto(doctor);
    }

    @Transactional
    public void delete(Long id) {
        Doctor doctor = doctorRepository.findById(id).orElseThrow();
        doctorRepository.delete(doctor);
    }

    @Transactional
    public @Nullable DoctorDto update(Long id, DoctorDto doctorDto) {
        Doctor doctor = doctorRepository.save(convertToDoctor(doctorDto, id));
        return convertToDto(doctor);
    }

    public DoctorDto convertToDto(Doctor doctor){
        DoctorDto doctorDto = new DoctorDto();
        doctorDto.setId(doctor.getId());
        doctorDto.setSpecialty(doctor.getSpecialty().getName());
        doctorDto.setName(doctor.getName());
        doctorDto.setAvailable(doctor.getAvailable());
        return doctorDto;
    }

    public Doctor convertToDoctor(DoctorDto doctorDto){
        Doctor doctor = new Doctor();
        Specialty specialty = specialtyRepository.findById(doctorDto.getSpecialtyId()).orElseThrow(()-> new NoSuchElementException("No se encontro la especialidad"));
        doctor.setName(doctorDto.getName());
        doctor.setSpecialty(specialty);
        doctor.setAvailable(doctorDto.getAvailable());
        return doctor;
    }

    public Doctor convertToDoctor(DoctorDto doctorDto, Long id){
        Doctor doctor = doctorRepository.findById(id).orElseThrow(() -> new NoSuchElementException("No se encontro el doctor"));
        Specialty specialty = specialtyRepository.findById(doctorDto.getSpecialtyId()).orElseThrow(()-> new NoSuchElementException("No se encontro la especialidad"));
        doctor.setName(doctorDto.getName());
        doctor.setSpecialty(specialty);
        doctor.setAvailable(doctorDto.getAvailable());
        return doctor;
    }

    @Transactional(readOnly = true)
    public @Nullable List<DoctorDto> findBySpecialtyName(String specialty) {
        List<Doctor> doctorList =  doctorRepository.findBySpecialtyName(specialty);
        List<DoctorDto> doctorDtos = new ArrayList<>();
        doctorList.forEach(doctor -> {
            doctorDtos.add(convertToDto(doctor));
        });
        return doctorDtos;
    }

    public @Nullable List<DoctorDto> findByNameContaining(String name) {
        List<Doctor> doctorList =  doctorRepository.findByNameContaining(name);
        List<DoctorDto> doctorDtos = new ArrayList<>();
        doctorList.forEach(doctor -> {
            doctorDtos.add(convertToDto(doctor));
        });
        return doctorDtos;
    }

    public @Nullable List<DoctorDto> findByAvailable(Boolean available) {
        List<Doctor> doctorList =  doctorRepository.findByAvailable(available);
        List<DoctorDto> doctorDtos = new ArrayList<>();
        doctorList.forEach(doctor -> {
            doctorDtos.add(convertToDto(doctor));
        });
        return doctorDtos;
    }

    @Transactional(readOnly = true)
    public @Nullable Map<String, Integer> cantidadCitas(Long id) {
        Doctor doctor = doctorRepository.findById(id).orElseThrow();
        return Map.of("Total",appointmentRepository.cantidadCitas(doctor));
    }

    @Transactional(readOnly = true)
    public @Nullable Map<String, Integer> cantidadCitasPorEstado(Long id, States state) {
        Doctor doctor = doctorRepository.findById(id).orElseThrow();
        return Map.of("Total",appointmentRepository.cantidadCitasPorEstado(doctor, state));
    }
}
