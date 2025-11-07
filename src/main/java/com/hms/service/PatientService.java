package com.hms.service;

import com.hms.dto.PatientDto;
import com.hms.entity.Patient;
import com.hms.repository.PatientRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PatientService {

    private final PatientRepository patientRepository;
    private final ModelMapper modelMapper;

    public PatientService(PatientRepository patientRepository, ModelMapper modelMapper) {
        this.patientRepository = patientRepository;
        this.modelMapper = modelMapper;
    }

    private Patient mapToEntity(PatientDto dto) {
        return modelMapper.map(dto, Patient.class);
    }

    private PatientDto mapToDto(Patient entity) {
        return modelMapper.map(entity, PatientDto.class);
    }

    public PatientDto addPatient(PatientDto dto) {
        Patient saved = patientRepository.save(mapToEntity(dto));
        return mapToDto(saved);
    }

    public List<PatientDto> getAllPatients() {
        return patientRepository.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    public PatientDto getPatientById(Long id) {
        return patientRepository.findById(id).map(this::mapToDto).orElse(null);
    }
}
