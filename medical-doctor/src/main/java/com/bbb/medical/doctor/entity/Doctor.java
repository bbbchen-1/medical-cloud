package com.bbb.medical.doctor.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.bbb.medical.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("doctor")
public class Doctor extends BaseEntity {

    private String name;
    private Long departmentId;
    private String title;
    private String specialty;
    private String phone;
    private String email;
    private Integer status;
}
