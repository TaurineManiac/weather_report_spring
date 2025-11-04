package org.example.depo_replica.service.imple;

import lombok.RequiredArgsConstructor;


import org.example.depo_replica.model.dto.WeatherData;
import org.example.depo_replica.service.inter.WeatherReportService;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


@Service
@RequiredArgsConstructor
public class WeatherReportServiceImplemented implements WeatherReportService {
    @Value("${openweather.api.key}")
    private String APIKey;
    private final RestTemplate restTemplate;
    private final List<String>  availableCities = Arrays.asList(
            "London", "Paris", "Moscow", "Tokyo", "New York",
            "Berlin", "Rome", "Madrid", "Beijing", "Sydney", "Minsk"
    );




    @Override
    public List<WeatherData> getWeatherDataInAllCities() {
        List<WeatherData> weatherDataList = new ArrayList<>();
        for(String cityName : availableCities) {
            weatherDataList.add(getWeatherDataByCityName(cityName));
        }
        return weatherDataList;
    }
    @Override
    public WeatherData getWeatherDataByCityName(String cityName) {
        String url = "http://api.openweathermap.org/data/2.5/weather?q=" + cityName +
                "&appid="+ APIKey + "&units=metric&lang=ru";
        return restTemplate.getForObject(url, WeatherData.class);
    }
}
