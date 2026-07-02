package com.bbb.medical.pharmacy.service;

import com.bbb.medical.common.PageResult;
import com.bbb.medical.pharmacy.entity.Inventory;

import java.util.List;

public interface InventoryService {

    Inventory create(Inventory inventory);

    Inventory getById(Long id);

    PageResult<Inventory> page(long page, long size, Long medicineId);

    Inventory update(Long id, Inventory inventory);

    void delete(Long id);

    List<Inventory> exportAll(Long medicineId);
}
