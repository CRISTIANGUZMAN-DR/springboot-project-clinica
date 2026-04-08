package com.cguzman.springboot_project_clinica.controllers;

import com.cguzman.springboot_project_clinica.dtos.SpecialtyDto;
import com.cguzman.springboot_project_clinica.services.SpecialtyService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("clinic/specialties")
public class SpecialtyController {

    @Autowired
    private SpecialtyService service;

    @GetMapping
    public ResponseEntity<List<SpecialtyDto>> findAll(){
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SpecialtyDto> findById(@PathVariable Long id){
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping()
    public ResponseEntity<SpecialtyDto> save(@Valid @RequestBody SpecialtyDto specialtyDto){
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(service.save(specialtyDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete (@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<SpecialtyDto> update(@PathVariable Long id, @Valid @RequestBody SpecialtyDto specialtyDto){
        return ResponseEntity.ok(service.update(id, specialtyDto));
    }
}
