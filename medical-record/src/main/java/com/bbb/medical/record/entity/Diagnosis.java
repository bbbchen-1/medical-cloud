package com.bbb.medical.record.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.bbb.medical.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("diagnosis")
public class Diagnosis extends BaseEntity {

    private Long recordId;
    private String icdCode;
    private String diagnosisName;
    private String diagnosisType;
    private String description;
}
