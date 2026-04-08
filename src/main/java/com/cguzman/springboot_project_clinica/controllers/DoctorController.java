package com.cguzman.springboot_project_clinica.controllers;

import com.cguzman.springboot_project_clinica.dtos.DoctorDto;
import com.cguzman.springboot_project_clinica.enums.States;
import com.cguzman.springboot_project_clinica.services.DoctorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/clinic/doctors")
public class DoctorController {

    @Autowired
    private DoctorService service;

    @GetMapping
    public ResponseEntity<List<DoctorDto>> findAll(){
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DoctorDto> findById(@PathVariable Long id){
        return ResponseEntity.ok(service.findById(id));
    }

    @GetMapping(params = "specialty")
    public ResponseEntity<List<DoctorDto>> findBySpecialtyName(@RequestParam String specialty){
        return ResponseEntity.ok(service.findBySpecialtyName(specialty));
    }

    @GetMapping(params = "name")
    public ResponseEntity<List<DoctorDto>> findByNameContaining(@RequestParam String name){
        return ResponseEntity.ok(service.findByNameContaining(name));
    }

    @GetMapping(params = "available")
    public ResponseEntity<List<DoctorDto>> findByAvailable(@RequestParam Boolean available){
        return ResponseEntity.ok(service.findByAvailable(available));
    }

    @GetMapping("/{id}/cantidad")
    public ResponseEntity<Map<String, Integer>> cantidadCitas(@PathVariable Long id){
        return ResponseEntity.ok(service.cantidadCitas(id));
    }

    @GetMapping(path = "/{id}/cantidad", params = "state")
    public ResponseEntity<Map<String, Integer>> cantidadCitasPorEstado(@PathVariable Long id, @RequestParam States state){
        return ResponseEntity.ok(service.cantidadCitasPorEstado(id, state));
    }

    @PostMapping
    public ResponseEntity<DoctorDto> save(@Valid @RequestBody DoctorDto doctorDto){
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(service.save(doctorDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete (@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<DoctorDto> update(@PathVariable Long id, @Valid @RequestBody DoctorDto doctorDto){
        return ResponseEntity.ok(service.update(id, doctorDto));
    }
}
