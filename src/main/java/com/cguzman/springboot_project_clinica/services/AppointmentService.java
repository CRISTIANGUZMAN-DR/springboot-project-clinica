package com.cguzman.springboot_project_clinica.services;

import com.cguzman.springboot_project_clinica.dtos.AppointmentDto;
import com.cguzman.springboot_project_clinica.entities.Appointment;
import com.cguzman.springboot_project_clinica.entities.Doctor;
import com.cguzman.springboot_project_clinica.entities.Patient;
import com.cguzman.springboot_project_clinica.enums.States;
import com.cguzman.springboot_project_clinica.repositories.AppointmentRepository;
import com.cguzman.springboot_project_clinica.repositories.DoctorRepository;
import com.cguzman.springboot_project_clinica.repositories.PatientRepository;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private DoctorService doctorService;

    @Autowired
    private PatientService patientService;

    @Transactional(readOnly = true)
    public @Nullable List<AppointmentDto> findAll() {
        List<Appointment> appointmentList = (List<Appointment>) appointmentRepository.findAll();
        List<AppointmentDto> appointmentDtos = new ArrayList<>();
        appointmentList.forEach(appointment -> {
            appointmentDtos.add(convertToDto(appointment));
        });
        return appointmentDtos;
    }

    @Transactional(readOnly = true)
    public @Nullable AppointmentDto findById(Long id) {
        return appointmentRepository.findById(id)
                .map(this::convertToDto).
                orElseThrow();
    }

    @Transactional(readOnly = true)
    public @Nullable List<AppointmentDto> findByDoctor(Long idDoctor) {
        Doctor doctor = doctorRepository.findById(idDoctor).orElseThrow(()-> new NoSuchElementException("No se encontro el doctor"));
        List<Appointment> appointmentList = appointmentRepository.findByDoctor(doctor);
        List<AppointmentDto> appointmentDtos = new ArrayList<>();
        appointmentList.forEach(appointment -> {
            appointmentDtos.add(convertToDto(appointment));
        });
        return appointmentDtos;
    }

    @Transactional(readOnly = true)
    public @Nullable List<AppointmentDto> findByPatient(Long idPatient) {
        Patient patient = patientRepository.findById(idPatient).orElseThrow(()-> new NoSuchElementException("No se encontro el paciente"));
        List<Appointment> appointmentList = appointmentRepository.findByPatient(patient);
        List<AppointmentDto> appointmentDtos = new ArrayList<>();
        appointmentList.forEach(appointment -> {
            appointmentDtos.add(convertToDto(appointment));
        });
        return appointmentDtos;
    }

    @Transactional(readOnly = true)
    public @Nullable List<AppointmentDto> findByState(States state) {
        List<Appointment> appointmentList = appointmentRepository.findByState(state);
        List<AppointmentDto> appointmentDtos = new ArrayList<>();
        appointmentList.forEach(appointment -> {
            appointmentDtos.add(convertToDto(appointment));
        });
        return appointmentDtos;
    }

    @Transactional(readOnly = true)
    public @Nullable List<AppointmentDto> findByPatientAndDateBetween(Long idPatient, LocalDate start, LocalDate end) {
        LocalDateTime startDb = start.atStartOfDay();
        LocalDateTime endDb = end.atTime(23,59,59);
        Patient patient = patientRepository.findById(idPatient).orElseThrow(()-> new NoSuchElementException("No se encontro el paciente"));
        List<Appointment> appointmentList = appointmentRepository.findByPatientAndDateBetween(patient, startDb, endDb);
        List<AppointmentDto> appointmentDtos = new ArrayList<>();
        appointmentList.forEach(appointment -> {
            appointmentDtos.add(convertToDto(appointment));
        });
        return appointmentDtos;
    }

    @Transactional
    public @Nullable AppointmentDto save(AppointmentDto appointmentDto) {
        Appointment appointment = appointmentRepository.save(convertToAppointment(appointmentDto));
        return convertToDto(appointment);
    }

    @Transactional
    public void delete(Long id) {
        Appointment appointment = appointmentRepository.findById(id).orElseThrow();
        appointmentRepository.delete(appointment);
    }

    @Transactional
    public @Nullable AppointmentDto update(Long id, AppointmentDto appointmentDto) {
        Appointment appointment = appointmentRepository.save(convertToAppointment(appointmentDto, id));
        return convertToDto(appointment);
    }

    public AppointmentDto convertToDto(Appointment appointment){
        AppointmentDto appointmentDto = new AppointmentDto();
        appointmentDto.setId(appointment.getId());
        appointmentDto.setDoctorDto(doctorService.convertToDto(appointment.getDoctor()));
        appointmentDto.setPatientDto(patientService.convertToDto(appointment.getPatient()));
        appointmentDto.setState(appointment.getState());
        appointmentDto.setDate(appointment.getDate());
        return appointmentDto;
    }

    public Appointment convertToAppointment(AppointmentDto appointmentDto){
        Appointment appointment = new Appointment();
        Doctor doctor = doctorRepository.findById(appointmentDto.getDoctorId()).orElseThrow(()-> new NoSuchElementException("No se encontro el doctor"));
        if(doctor.getAvailable() == false){
            throw new RuntimeException("El doctor no esta activo en este momento");
        }
        Patient patient = patientRepository.findById(appointmentDto.getPatientId()).orElseThrow(()-> new NoSuchElementException("No se encontro el paciente"));
        if(patient.getActive() == false){
            throw new RuntimeException("El paciente no esta activo en este momento");
        }
        appointment.addDoctor(doctor);
        appointment.addPatient(patient);
        appointment.setDate(appointmentDto.getDate());
        appointment.setState(appointmentDto.getState());
        return appointment;
    }

    public Appointment convertToAppointment(AppointmentDto appointmentDto, Long id){
        Appointment appointment = appointmentRepository.findById(id).orElseThrow(()-> new NoSuchElementException("No se encontro la cita"));
        Doctor doctor = doctorRepository.findById(appointmentDto.getDoctorId()).orElseThrow(()-> new NoSuchElementException("No se encontro el doctor"));
        if(doctor.getAvailable() == false){
            throw new RuntimeException("El doctor no esta activo en este momento");
        }
        Patient patient = patientRepository.findById(appointmentDto.getPatientId()).orElseThrow(()-> new NoSuchElementException("No se encontro el paciente"));
        if(patient.getActive() == false){
            throw new RuntimeException("El paciente no esta activo en este momento");
        }
        appointment.addDoctor(doctor);
        appointment.addPatient(patient);
        appointment.setDate(appointmentDto.getDate());
        appointment.setState(appointmentDto.getState());
        return appointment;
    }

    @Transactional
    public void changeStateAppointmentCompleted(Appointment appointment){
        appointment.setState(States.COMPLETED);
        appointmentRepository.save(appointment);
    }

    @Transactional
    public @Nullable AppointmentDto changeState(Long id, States state) {
         Appointment appointment = appointmentRepository.findById(id).orElseThrow();
         appointment.setState(state);
         return convertToDto(appointmentRepository.save(appointment));
    }
}
