package com.cguzman.springboot_project_clinica.controllers;

import com.cguzman.springboot_project_clinica.dtos.AppointmentDto;
import com.cguzman.springboot_project_clinica.enums.States;
import com.cguzman.springboot_project_clinica.services.AppointmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/clinic/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService service;

    @GetMapping
    public ResponseEntity<List<AppointmentDto>> findAll(){
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AppointmentDto> findById(@PathVariable Long id){
        return ResponseEntity.ok(service.findById(id));
    }

    @GetMapping("/doctor/{idDoctor}")
    public ResponseEntity<List<AppointmentDto>> findByDoctor(@PathVariable Long idDoctor){
        return ResponseEntity.ok(service.findByDoctor(idDoctor));
    }

    @GetMapping("/patient/{idPatient}")
    public ResponseEntity<List<AppointmentDto>> findByPatient(@PathVariable Long idPatient){
        return ResponseEntity.ok(service.findByPatient(idPatient));
    }

    @GetMapping(path = "/patient/{idPatient}", params = {"start","end"})
    public ResponseEntity<List<AppointmentDto>> findByPatientAndDateBetween(@PathVariable Long idPatient, @RequestParam LocalDate start, @RequestParam LocalDate end){
        return ResponseEntity.ok(service.findByPatientAndDateBetween(idPatient, start, end));
    }

    @GetMapping(params = "state")
    public ResponseEntity<List<AppointmentDto>> findByState(@RequestParam States state){
        return ResponseEntity.ok(service.findByState(state));
    }

    @PostMapping
    public ResponseEntity<AppointmentDto> save(@Valid @RequestBody AppointmentDto appointmentDto){
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(service.save(appointmentDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete (@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<AppointmentDto> update(@PathVariable Long id, @Valid @RequestBody AppointmentDto appointmentDto){
        return ResponseEntity.ok(service.update(id, appointmentDto));
    }

    @PatchMapping("/state/{id}")
    public ResponseEntity<AppointmentDto> changeState(@PathVariable Long id, @RequestBody AppointmentDto appointmentDto){
        return ResponseEntity.ok(service.changeState(id, appointmentDto.getState()));
    }
}
