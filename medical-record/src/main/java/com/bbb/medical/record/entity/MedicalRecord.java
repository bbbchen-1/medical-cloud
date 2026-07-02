package com.bbb.medical.record.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.bbb.medical.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("medical_record")
public class MedicalRecord extends BaseEntity {

    private Long patientId;
    private Long doctorId;
    private Long appointmentId;
    private LocalDateTime visitTime;
    private String chiefComplaint;
    private String presentIllness;
    private String patientName;
    private String doctorName;
}
