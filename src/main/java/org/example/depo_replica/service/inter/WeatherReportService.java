package org.example.depo_replica.service.inter;

import org.example.depo_replica.model.dto.WeatherData;

import java.util.ArrayList;
import java.util.List;


public interface WeatherReportService {
    List<WeatherData> getWeatherDataInAllCities();
    WeatherData getWeatherDataByCityName(String cityName);


}
