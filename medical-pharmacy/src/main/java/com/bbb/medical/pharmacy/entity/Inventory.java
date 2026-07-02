package com.bbb.medical.pharmacy.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.bbb.medical.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("inventory")
public class Inventory extends BaseEntity {

    private Long medicineId;
    private Integer quantity;
    private Integer minStock;
    private LocalDate expiryDate;
    private String batchNo;
    private String warehouse;
}
