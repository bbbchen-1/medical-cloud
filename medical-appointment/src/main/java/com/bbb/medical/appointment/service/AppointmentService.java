package com.bbb.medical.appointment.service;

import com.bbb.medical.appointment.entity.Appointment;
import com.bbb.medical.common.PageResult;

import java.util.List;

public interface AppointmentService {

    Appointment create(Appointment appointment);

    Appointment getById(Long id);

    PageResult<Appointment> page(long page, long size, Long patientId, Long doctorId);

    Appointment update(Long id, Appointment appointment);

    void delete(Long id);

    List<Appointment> exportAll(Long patientId);
}
