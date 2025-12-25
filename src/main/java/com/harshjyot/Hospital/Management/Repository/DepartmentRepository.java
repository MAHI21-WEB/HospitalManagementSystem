package com.harshjyot.Hospital.Management.Repository;

import com.harshjyot.Hospital.Management.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}