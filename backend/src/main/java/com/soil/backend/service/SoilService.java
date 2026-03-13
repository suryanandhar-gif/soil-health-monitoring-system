package com.soil.backend.service;

import com.soil.backend.model.SoilData;
import org.springframework.stereotype.Service;
import org.springframework.stereotype.Service;

@Service
public class SoilService {

    public SoilData calculateHealth(SoilData data) {

        int moistureScore = data.getMoisture();
        int tempScore = 100 - Math.abs(28 - data.getTemperature());

        int nScore = 100 - Math.abs(120 - data.getNitrogen());
        int pScore = 100 - Math.abs(60 - data.getPhosphorus());
        int kScore = 100 - Math.abs(50 - data.getPotassium());

        int health = (moistureScore + tempScore + nScore + pScore + kScore) / 5;

        data.setHealth(health);

        return data;
    }
}