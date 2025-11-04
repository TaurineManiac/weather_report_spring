package org.example.depo_replica.controller;

import lombok.RequiredArgsConstructor;
import org.example.depo_replica.model.dto.WeatherData;
import org.example.depo_replica.model.dto.WeatherRequest;
import org.example.depo_replica.service.inter.WeatherReportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/weather")
@RequiredArgsConstructor
public class WeatherController {
    private final WeatherReportService weatherReportService;

    @PostMapping
    public ResponseEntity<WeatherData> getWeatherDataByCityName(@RequestBody WeatherRequest cityName) {
        return ResponseEntity.ok(weatherReportService.getWeatherDataByCityName(cityName.getCityName()));
    }
}
