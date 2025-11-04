package org.example.depo_replica.model.dto;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.Instant;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class WeatherData {
    private Coord coord;
    private Weather[]  weather;
    private String base;
    private Main main;
    private Wind wind;
    private Clouds clouds;
    private int visibility;
    private long dt;
    private Sys sys;
    private int timezone;
    private long id;
    private String name;
    private int cod;
}


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
class Coord{
    private double lon;
    private double lat;
}

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
class Weather{
    private int id;
    private String main;
    private String description;
    private String icon;
}

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
class Main{
    private double temp;
    @JsonProperty("feels_like")
    private double feelsLike;
    @JsonProperty("temp_min")
    private double tempMin;
    @JsonProperty("temp_max")
    private double tempMax;
    private int pressure;
    private int humidity;

}

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
class Wind{
    private double speed;
    private int deg;
}

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
class Clouds{
    private int all;
}

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
class Sys{
    private int type;
    private long id;
    private String country;
    private Instant sunrise;
    private Instant sunset;
}
