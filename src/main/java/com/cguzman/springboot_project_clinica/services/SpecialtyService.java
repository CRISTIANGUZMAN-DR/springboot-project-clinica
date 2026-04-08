package com.cguzman.springboot_project_clinica.services;

import com.cguzman.springboot_project_clinica.dtos.SpecialtyDto;
import com.cguzman.springboot_project_clinica.entities.Specialty;
import com.cguzman.springboot_project_clinica.repositories.SpecialtyRepository;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class SpecialtyService {

    @Autowired
    private SpecialtyRepository specialtyRepository;

    @Transactional(readOnly = true)
    public @Nullable List<SpecialtyDto> findAll() {
        List<Specialty> specialtyList = (List<Specialty>) specialtyRepository.findAll();
        List<SpecialtyDto> specialtyDtos = new ArrayList<>();
        specialtyList.forEach(specialty -> {
            specialtyDtos.add(convertToDto(specialty));
        });
        return specialtyDtos;
    }

    @Transactional(readOnly = true)
    public @Nullable SpecialtyDto findById(Long id) {
        return specialtyRepository.findById(id)
                .map(this::convertToDto).
                orElseThrow();
    }

    @Transactional
    public @Nullable SpecialtyDto save(SpecialtyDto specialtyDto) {
        Specialty specialty = specialtyRepository.save(convertToSpecialty(specialtyDto));
        return convertToDto(specialty);
    }

    @Transactional
    public void delete(Long id) {
        Specialty specialty = specialtyRepository.findById(id).orElseThrow();
        specialtyRepository.delete(specialty);
    }

    @Transactional
    public @Nullable SpecialtyDto update(Long id, SpecialtyDto specialtyDto) {
        Specialty specialty = specialtyRepository.save(convertToSpecialty(specialtyDto, id));
        return convertToDto(specialty);
    }

    public SpecialtyDto convertToDto(Specialty specialty){
        SpecialtyDto specialtyDto = new SpecialtyDto();
        specialtyDto.setId(specialty.getId());
        specialtyDto.setName(specialty.getName());
        return specialtyDto;
    }

    public Specialty convertToSpecialty(SpecialtyDto specialtyDto){
        Specialty specialty = new Specialty();
        specialty.setName(specialtyDto.getName());
        return specialty;
    }

    public Specialty convertToSpecialty(SpecialtyDto specialtyDto, Long id){
        Specialty specialty = specialtyRepository.findById(id).orElseThrow();
        specialty.setName(specialtyDto.getName());
        return specialty;
    }


}
