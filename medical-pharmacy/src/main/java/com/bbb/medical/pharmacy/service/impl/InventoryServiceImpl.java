package com.bbb.medical.pharmacy.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.bbb.medical.common.PageResult;
import com.bbb.medical.common.exception.BusinessException;
import com.bbb.medical.pharmacy.entity.Inventory;
import com.bbb.medical.pharmacy.mapper.InventoryMapper;
import com.bbb.medical.pharmacy.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    private final InventoryMapper inventoryMapper;

    @Override
    @CacheEvict(value = "pharmacy", allEntries = true)
    public Inventory create(Inventory inventory) {
        inventoryMapper.insert(inventory);
        return inventory;
    }

    @Override
    @Cacheable(value = "pharmacy", key = "'inventory:' + #id")
    public Inventory getById(Long id) {
        Inventory inventory = inventoryMapper.selectById(id);
        if (inventory == null) {
            throw new BusinessException("库存不存在");
        }
        return inventory;
    }

    @Override
    @Cacheable(value = "pharmacy", key = "'inventory:page:' + #page + ':' + #size + ':' + (#medicineId == null ? '' : #medicineId)")
    public PageResult<Inventory> page(long page, long size, Long medicineId) {
        LambdaQueryWrapper<Inventory> wrapper = new LambdaQueryWrapper<>();
        if (medicineId != null) {
            wrapper.eq(Inventory::getMedicineId, medicineId);
        }
        Page<Inventory> result = inventoryMapper.selectPage(new Page<>(page, size), wrapper);
        return PageResult.of(result.getTotal(), page, size, result.getRecords());
    }

    @Override
    @CacheEvict(value = "pharmacy", allEntries = true)
    public Inventory update(Long id, Inventory inventory) {
        getById(id);
        inventory.setId(id);
        inventoryMapper.updateById(inventory);
        return inventory;
    }

    @Override
    @CacheEvict(value = "pharmacy", allEntries = true)
    public void delete(Long id) {
        if (inventoryMapper.selectById(id) == null) {
            throw new BusinessException("库存不存在");
        }
        inventoryMapper.deleteById(id);
    }

    @Override
    public List<Inventory> exportAll(Long medicineId) {
        LambdaQueryWrapper<Inventory> wrapper = new LambdaQueryWrapper<>();
        if (medicineId != null) {
            wrapper.eq(Inventory::getMedicineId, medicineId);
        }
        return inventoryMapper.selectList(wrapper);
    }
}
