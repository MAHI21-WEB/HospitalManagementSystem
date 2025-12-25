package com.harshjyot.Hospital.Management.Repository;

import com.harshjyot.Hospital.Management.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}