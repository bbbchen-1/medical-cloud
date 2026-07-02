package com.bbb.medical.pharmacy.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.bbb.medical.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("medicine")
public class Medicine extends BaseEntity {

    private String name;
    private String code;
    private String category;
    private String specification;
    private String unit;
    private BigDecimal price;
    private String manufacturer;
}
