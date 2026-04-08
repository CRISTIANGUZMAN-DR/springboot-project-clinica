package com.cguzman.springboot_project_clinica.controllers;

import com.cguzman.springboot_project_clinica.dtos.PatientDto;
import com.cguzman.springboot_project_clinica.services.PatientService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clinic/patients")
public class PatientController {

    @Autowired
    private PatientService service;

    @GetMapping
    public ResponseEntity<List<PatientDto>> findAll(){
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PatientDto> findById(@PathVariable Long id){
        return ResponseEntity.ok(service.findById(id));
    }

    @GetMapping(params = "name")
    public ResponseEntity<List<PatientDto>> findByNameContaining(@RequestParam String name){
        return ResponseEntity.ok(service.findByNameContaining(name));
    }

    @PostMapping
    public ResponseEntity<PatientDto> save(@Valid @RequestBody PatientDto patientDto){
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(service.save(patientDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete (@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<PatientDto> update(@PathVariable Long id, @Valid @RequestBody PatientDto patientDto){
        return ResponseEntity.ok(service.update(id, patientDto));
    }

    @PatchMapping("/{id}/active")
    public ResponseEntity<?> active(@PathVariable Long id, @RequestBody PatientDto patientDto){
        service.active(id, patientDto.getActive());
        return ResponseEntity.ok().build();
    }
}
