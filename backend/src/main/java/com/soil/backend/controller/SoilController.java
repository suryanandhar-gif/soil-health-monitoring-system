package com.soil.backend.controller;

import com.soil.backend.model.SoilData;
import com.soil.backend.service.SoilService;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
public class SoilController {

    private SoilData currentData = new SoilData();

    private final SoilService soilService;

    public SoilController(SoilService soilService) {
        this.soilService = soilService;
    }

    @PostMapping("/sensor-data")
    public SoilData receiveSensor(@RequestBody SoilData data) {

        currentData = soilService.calculateHealth(data);

        return currentData;
    }

    @GetMapping("/soil-data")
    public SoilData getSoilData() {
        return currentData;
    }
}
