package com.bbb.medical.appointment.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.bbb.medical.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("appointment")
public class Appointment extends BaseEntity {

    private Long patientId;
    private Long doctorId;
    private Long scheduleId;
    private LocalDateTime appointmentTime;
    private String status;
    private String remark;
    private String patientName;
    private String doctorName;
}
