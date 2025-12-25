package com.harshjyot.Hospital.Management.dto;


import com.harshjyot.Hospital.Management.entity.type.BloodGroupType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class BloodGroupCountResponseEntity {

    private BloodGroupType BloodGroupType;
    private Long count;

}
