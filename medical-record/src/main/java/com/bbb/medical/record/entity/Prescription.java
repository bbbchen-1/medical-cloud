package com.bbb.medical.record.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.bbb.medical.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("prescription")
public class Prescription extends BaseEntity {

    private Long recordId;
    private Long medicineId;
    private String medicineName;
    private String dosage;
    private String frequency;
    private Integer quantity;
    private String usageMethod;
}
