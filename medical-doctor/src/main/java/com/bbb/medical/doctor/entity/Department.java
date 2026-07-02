package com.bbb.medical.doctor.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.bbb.medical.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("department")
public class Department extends BaseEntity {

    private String name;
    private String code;
    private String description;
    private String location;
}
