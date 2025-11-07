package com.hms.service;

import com.hms.dto.DoctorDto;
import com.hms.entity.Doctor;
import com.hms.repository.DoctorRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DoctorService {
    private final DoctorRepository doctorRepository;
    private final ModelMapper modelMapper;

    public DoctorService(DoctorRepository doctorRepository, ModelMapper modelMapper) {
        this.doctorRepository = doctorRepository;
        this.modelMapper = modelMapper;
    }

    private Doctor mapToEntity(DoctorDto dto) {
        return modelMapper.map(dto, Doctor.class);
    }

    private DoctorDto mapToDto(Doctor entity) {
        return modelMapper.map(entity, DoctorDto.class);
    }

    public DoctorDto addDoctor(DoctorDto dto) {
        Doctor saved = doctorRepository.save(mapToEntity(dto));
        return mapToDto(saved);
    }

    public List<DoctorDto> getAllDoctors() {
        return doctorRepository.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    public DoctorDto getDoctorById(Long id) {
        return doctorRepository.findById(id).map(this::mapToDto).orElse(null);
    }
}
