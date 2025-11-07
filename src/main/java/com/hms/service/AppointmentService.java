package com.hms.service;

import com.hms.dto.AppointmentDto;
import com.hms.entity.Appointment;
import com.hms.entity.Doctor;
import com.hms.entity.Patient;
import com.hms.repository.AppointmentRepository;
import com.hms.repository.DoctorRepository;
import com.hms.repository.PatientRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final ModelMapper modelMapper;

    public AppointmentService(AppointmentRepository appointmentRepository, PatientRepository patientRepository, DoctorRepository doctorRepository, ModelMapper modelMapper) {
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
        this.modelMapper = modelMapper;
    }

    private Appointment mapToEntity(AppointmentDto dto) {
        Appointment ap = new Appointment();
        if (dto.getId() != null) ap.setId(dto.getId());
        Patient p = patientRepository.findById(dto.getPatientId()).orElse(null);
        Doctor d = doctorRepository.findById(dto.getDoctorId()).orElse(null);
        ap.setPatient(p);
        ap.setDoctor(d);
        ap.setStartTime(dto.getStartTime());
        ap.setEndTime(dto.getEndTime());
        ap.setPurpose(dto.getPurpose());
        return ap;
    }

    private AppointmentDto mapToDto(Appointment ap) {
        AppointmentDto dto = new AppointmentDto();
        dto.setId(ap.getId());
        dto.setPatientId(ap.getPatient()!=null?ap.getPatient().getId():null);
        dto.setDoctorId(ap.getDoctor()!=null?ap.getDoctor().getId():null);
        dto.setStartTime(ap.getStartTime());
        dto.setEndTime(ap.getEndTime());
        dto.setPurpose(ap.getPurpose());
        return dto;
    }

    @Transactional
    public AppointmentDto bookAppointment(AppointmentDto dto) {
        if (dto.getPatientId()==null || dto.getDoctorId()==null) throw new IllegalArgumentException("patientId and doctorId required");
        Patient patient = patientRepository.findById(dto.getPatientId()).orElseThrow(() -> new IllegalArgumentException("Patient not found"));
        Doctor doctor = doctorRepository.findById(dto.getDoctorId()).orElseThrow(() -> new IllegalArgumentException("Doctor not found"));

        List<Appointment> conflicts = appointmentRepository.findByDoctorAndStartTimeLessThanEqualAndEndTimeGreaterThanEqual(doctor, dto.getEndTime(), dto.getStartTime());
        if (!conflicts.isEmpty()) throw new IllegalStateException("Requested slot conflicts with existing appointment");
        Appointment saved = appointmentRepository.save(mapToEntity(dto));
        return mapToDto(saved);
    }

    public List<AppointmentDto> getAppointmentsByPatient(Long patientId) {
        return appointmentRepository.findByPatientId(patientId).stream().map(this::mapToDto).collect(Collectors.toList());
    }
}
