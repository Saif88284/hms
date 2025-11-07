package com.hms.service;

import com.hms.dto.MedicalRecordDto;
import com.hms.entity.MedicalRecord;
import com.hms.entity.Patient;
import com.hms.repository.MedicalRecordRepository;
import com.hms.repository.PatientRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MedicalRecordService {
    private final MedicalRecordRepository repo;
    private final PatientRepository patientRepository;
    private final ModelMapper modelMapper;

    public MedicalRecordService(MedicalRecordRepository repo, PatientRepository patientRepository, ModelMapper modelMapper) {
        this.repo = repo;
        this.patientRepository = patientRepository;
        this.modelMapper = modelMapper;
    }

    private MedicalRecord mapToEntity(MedicalRecordDto dto) {
        MedicalRecord r = new MedicalRecord();
        if (dto.getId()!=null) r.setId(dto.getId());
        Patient p = patientRepository.findById(dto.getPatientId()).orElse(null);
        r.setPatient(p);
        r.setNotes(dto.getNotes());
        return r;
    }

    private MedicalRecordDto mapToDto(MedicalRecord r) {
        MedicalRecordDto dto = new MedicalRecordDto();
        dto.setId(r.getId());
        dto.setPatientId(r.getPatient()!=null? r.getPatient().getId():null);
        dto.setNotes(r.getNotes());
        return dto;
    }

    public MedicalRecordDto addRecord(MedicalRecordDto dto) {
        if (dto.getPatientId()==null) throw new IllegalArgumentException("patientId required");
        Patient p = patientRepository.findById(dto.getPatientId()).orElseThrow(() -> new IllegalArgumentException("Patient not found"));
        MedicalRecord saved = repo.save(mapToEntity(dto));
        return mapToDto(saved);
    }

    public List<MedicalRecordDto> getByPatient(Long patientId) {
        return repo.findByPatientId(patientId).stream().map(this::mapToDto).collect(Collectors.toList());
    }
}
