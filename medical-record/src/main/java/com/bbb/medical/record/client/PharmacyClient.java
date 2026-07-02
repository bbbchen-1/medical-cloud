package com.bbb.medical.record.client;

import com.bbb.medical.common.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Map;

@FeignClient(name = "medical-pharmacy")
public interface PharmacyClient {

    @GetMapping("/api/medicines/{id}")
    Result<Map<String, Object>> getMedicine(@PathVariable("id") Long id);
}
