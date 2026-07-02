package com.bbb.medical.doctor.service;

import com.bbb.medical.common.PageResult;
import com.bbb.medical.doctor.entity.Schedule;

import java.util.List;

public interface ScheduleService {

    Schedule create(Schedule schedule);

    Schedule getById(Long id);

    PageResult<Schedule> page(long page, long size, Long doctorId);

    Schedule update(Long id, Schedule schedule);

    void delete(Long id);

    List<Schedule> exportAll(Long doctorId);
}
