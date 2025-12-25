package com.harshjyot.Hospital.Management;


import com.harshjyot.Hospital.Management.Repository.PatientRepository;
import com.harshjyot.Hospital.Management.dto.BloodGroupCountResponseEntity;
import com.harshjyot.Hospital.Management.entity.Patient;
import com.harshjyot.Hospital.Management.entity.type.BloodGroupType;
import com.harshjyot.Hospital.Management.serivce.PatientService;
import net.minidev.json.JSONUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import java.util.List;

@SpringBootTest
//@TestPropertySource(properties = "spring.sql.init.mode=never")
public class PatientTests {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepository()
    {
        List<Patient> patientList = patientRepository.findAll();
        System.out.println(patientList);
    }

    @Test
    public void testTransactionMethods()
    {
        List<Patient> patient= patientRepository.findByBloodGroup(BloodGroupType.A_POSITIVE);
        for(Patient i:patient) System.out.println(i);

        List<BloodGroupCountResponseEntity> bloodGroupCount= patientRepository.countEachBloodGroupType();
        for(BloodGroupCountResponseEntity bgtype:bloodGroupCount)
            System.out.println(bgtype);

    }



}
