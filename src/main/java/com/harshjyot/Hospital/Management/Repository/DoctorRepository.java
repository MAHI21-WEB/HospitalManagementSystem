package com.harshjyot.Hospital.Management.Repository;

import com.harshjyot.Hospital.Management.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}