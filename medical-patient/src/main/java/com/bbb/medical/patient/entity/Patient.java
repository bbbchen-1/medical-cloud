package com.bbb.medical.patient.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.bbb.medical.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("patient")
public class Patient extends BaseEntity {

    private String name;
    private String idCard;
    private String gender;
    private LocalDate birthDate;
    private String phone;
    private String address;
    private String bloodType;
    private String allergyHistory;
}
