package com.cguzman.springboot_project_clinica.services;

import com.cguzman.springboot_project_clinica.dtos.MedicalRecordDto;
import com.cguzman.springboot_project_clinica.entities.Appointment;
import com.cguzman.springboot_project_clinica.entities.MedicalRecord;
import com.cguzman.springboot_project_clinica.entities.Patient;
import com.cguzman.springboot_project_clinica.enums.States;
import com.cguzman.springboot_project_clinica.repositories.AppointmentRepository;
import com.cguzman.springboot_project_clinica.repositories.MedicalRecordRepository;
import com.cguzman.springboot_project_clinica.repositories.PatientRepository;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
public class MedicalRecordService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private MedicalRecordRepository medicalRecordRepository;

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private PatientRepository patientRepository;

    @Transactional(readOnly = true)
    public @Nullable List<MedicalRecordDto> findAll() {
        List<MedicalRecord> medicalRecordList = (List<MedicalRecord>) medicalRecordRepository.findAll();
        List<MedicalRecordDto> medicalRecordDtos = new ArrayList<>();
        medicalRecordList.forEach(medicalRecord -> {
            medicalRecordDtos.add(convertToDto(medicalRecord));
        });
        return medicalRecordDtos;
    }

    @Transactional(readOnly = true)
    public @Nullable MedicalRecordDto findById(Long id) {
        return medicalRecordRepository.findById(id)
                .map(this::convertToDto)
                .orElseThrow();
    }

    @Transactional(readOnly = true)
    public @Nullable List<MedicalRecordDto> findByPatientId(Long idPatient) {
        List<MedicalRecord> medicalRecordList =  medicalRecordRepository.findByPatientId(idPatient);
        List<MedicalRecordDto> medicalRecordDtos = new ArrayList<>();
        medicalRecordList.forEach(medicalRecord -> {
            medicalRecordDtos.add(convertToDto(medicalRecord));
        });
        return medicalRecordDtos;
    }

    @Transactional(readOnly = true)
    public @Nullable List<MedicalRecordDto> consultasPorPacienteOrdenadasDescendente(Long idPatient) {
        Patient patient = patientRepository.findById(idPatient).orElseThrow(()-> new NoSuchElementException("No se encontro el paciente"));
        List<MedicalRecord> medicalRecordList =  medicalRecordRepository.consultasPorPacienteOrdenadasDescendente(patient);
        List<MedicalRecordDto> medicalRecordDtos = new ArrayList<>();
        medicalRecordList.forEach(medicalRecord -> {
            medicalRecordDtos.add(convertToDto(medicalRecord));
        });
        return medicalRecordDtos;
    }

    @Transactional(readOnly = true)
    public @Nullable Map<String,Double> costForPatientId(Long idPatient) {
        Double total = medicalRecordRepository.costForPatientId(idPatient);
        return Map.of("total", total != null ? total : 0D);
    }

    @Transactional
    public @Nullable MedicalRecordDto save(MedicalRecordDto medicalRecordDto) {
        MedicalRecord medicalRecord = medicalRecordRepository.save(convertToMedicalRecord(medicalRecordDto));
        appointmentService.changeStateAppointmentCompleted(medicalRecord.getAppointment());
        return convertToDto(medicalRecord);
    }

    @Transactional
    public void delete(Long id) {
        MedicalRecord medicalRecord = medicalRecordRepository.findById(id).orElseThrow();
        medicalRecordRepository.delete(medicalRecord);
    }

    @Transactional
    public @Nullable MedicalRecordDto update(Long id, MedicalRecordDto medicalRecordDto) {
        MedicalRecord medicalRecord = medicalRecordRepository.save(convertToMedicalRecord(medicalRecordDto, id));
        return convertToDto(medicalRecord);
    }

    public MedicalRecordDto convertToDto(MedicalRecord medicalRecord){
        MedicalRecordDto medicalRecordDto = new MedicalRecordDto();
        medicalRecordDto.setId(medicalRecord.getId());
        medicalRecordDto.setAppointmentDto(appointmentService.convertToDto(medicalRecord.getAppointment()));
        medicalRecordDto.setCost(medicalRecord.getCost());
        return medicalRecordDto;
    }

    public MedicalRecord convertToMedicalRecord(MedicalRecordDto medicalRecordDto){
        MedicalRecord medicalRecord = new MedicalRecord();
        Appointment appointment = appointmentRepository.findById(medicalRecordDto.getAppointmentId()).orElseThrow(()-> new NoSuchElementException("No se encontro la cita"));
        if(appointment.getState() == States.CANCELLED){
            throw new RuntimeException("No se puede generar un historial porque la cita fue cancelada");
        }
        medicalRecord.setAppointment(appointment);
        medicalRecord.setCost(medicalRecordDto.getCost());
        return medicalRecord;
    }

    public MedicalRecord convertToMedicalRecord(MedicalRecordDto medicalRecordDto, Long id){
        MedicalRecord medicalRecord = medicalRecordRepository.findById(id).orElseThrow(()-> new NoSuchElementException("No se encontro el historial"));
        Appointment appointment = appointmentRepository.findById(medicalRecordDto.getAppointmentId()).orElseThrow(()-> new NoSuchElementException("No se encontro la cita"));
        medicalRecord.setAppointment(appointment);
        medicalRecord.setCost(medicalRecordDto.getCost());
        return medicalRecord;
    }



}
