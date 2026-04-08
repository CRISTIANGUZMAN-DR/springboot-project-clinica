package com.cguzman.springboot_project_clinica.controllers;

import com.cguzman.springboot_project_clinica.dtos.MedicalRecordDto;
import com.cguzman.springboot_project_clinica.services.MedicalRecordService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/clinic/records")
public class MedicalRecordController {
    @Autowired
    private MedicalRecordService service;

    @GetMapping
    public ResponseEntity<List<MedicalRecordDto>> findAll(){
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MedicalRecordDto> findById(@PathVariable Long id){
        return ResponseEntity.ok(service.findById(id));
    }

    @GetMapping("/patient/{idPatient}")
    public ResponseEntity<List<MedicalRecordDto>> findByPatientId(@PathVariable Long idPatient){
        return ResponseEntity.ok(service.findByPatientId(idPatient));
    }

    @GetMapping("/patient/{idPatient}/recent")
    public ResponseEntity<List<MedicalRecordDto>> consultasPorPacienteOrdenadasDescendente(@PathVariable Long idPatient){
        return ResponseEntity.ok(service.consultasPorPacienteOrdenadasDescendente(idPatient));
    }

    @GetMapping("/cost/patient/{idPatient}")
    public ResponseEntity<Map<String,Double>> costForPatientId(@PathVariable Long idPatient){
        return ResponseEntity.ok(service.costForPatientId(idPatient));
    }

    @PostMapping
    public ResponseEntity<MedicalRecordDto> save(@Valid @RequestBody MedicalRecordDto medicalRecordDto){
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(service.save(medicalRecordDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete (@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<MedicalRecordDto> update(@PathVariable Long id, @Valid @RequestBody MedicalRecordDto medicalRecordDto){
        return ResponseEntity.ok(service.update(id, medicalRecordDto));
    }
}
