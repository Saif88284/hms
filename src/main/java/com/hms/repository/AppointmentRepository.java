package com.hms.repository;

import com.hms.entity.Appointment;
import com.hms.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByDoctorAndStartTimeLessThanEqualAndEndTimeGreaterThanEqual(Doctor doctor, LocalDateTime end, LocalDateTime start);
    List<Appointment> findByPatientId(Long patientId);
}
