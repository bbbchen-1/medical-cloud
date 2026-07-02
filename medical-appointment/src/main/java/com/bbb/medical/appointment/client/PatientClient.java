package com.bbb.medical.appointment.client;

import com.bbb.medical.common.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Map;

@FeignClient(name = "medical-patient")
public interface PatientClient {

    @GetMapping("/api/patients/{id}")
    Result<Map<String, Object>> getPatient(@PathVariable("id") Long id);
}
