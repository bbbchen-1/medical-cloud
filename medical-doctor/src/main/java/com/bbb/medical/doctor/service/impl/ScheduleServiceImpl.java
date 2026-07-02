package com.bbb.medical.doctor.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.bbb.medical.common.PageResult;
import com.bbb.medical.common.exception.BusinessException;
import com.bbb.medical.doctor.entity.Schedule;
import com.bbb.medical.doctor.mapper.ScheduleMapper;
import com.bbb.medical.doctor.service.ScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ScheduleServiceImpl implements ScheduleService {

    private final ScheduleMapper scheduleMapper;

    @Override
    public Schedule create(Schedule schedule) {
        if (schedule.getBookedCount() == null) {
            schedule.setBookedCount(0);
        }
        scheduleMapper.insert(schedule);
        return schedule;
    }

    @Override
    public Schedule getById(Long id) {
        Schedule schedule = scheduleMapper.selectById(id);
        if (schedule == null) {
            throw new BusinessException("排班不存在");
        }
        return schedule;
    }

    @Override
    public PageResult<Schedule> page(long page, long size, Long doctorId) {
        LambdaQueryWrapper<Schedule> wrapper = new LambdaQueryWrapper<>();
        if (doctorId != null) {
            wrapper.eq(Schedule::getDoctorId, doctorId);
        }
        Page<Schedule> result = scheduleMapper.selectPage(new Page<>(page, size), wrapper);
        return PageResult.of(result.getTotal(), page, size, result.getRecords());
    }

    @Override
    public Schedule update(Long id, Schedule schedule) {
        getById(id);
        schedule.setId(id);
        scheduleMapper.updateById(schedule);
        return schedule;
    }

    @Override
    public void delete(Long id) {
        if (scheduleMapper.selectById(id) == null) {
            throw new BusinessException("排班不存在");
        }
        scheduleMapper.deleteById(id);
    }

    @Override
    public List<Schedule> exportAll(Long doctorId) {
        LambdaQueryWrapper<Schedule> wrapper = new LambdaQueryWrapper<>();
        if (doctorId != null) {
            wrapper.eq(Schedule::getDoctorId, doctorId);
        }
        return scheduleMapper.selectList(wrapper);
    }
}
