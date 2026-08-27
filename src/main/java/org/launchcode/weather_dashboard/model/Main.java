package org.launchcode.weather_dashboard.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

// This class represents the properties we want from the "main" key of
// the JSON payload received from OpenWeatherMap.


// class names are all descriptive
// Code is well organized and easy  to read and follow
// No bugs found other than unused setters which we were instructed to create
// mapping is done clearly as far as I could tell
// yes all errors are handled gracefully

@JsonIgnoreProperties(ignoreUnknown = true)
public class Main {

    private double temp;
    @JsonProperty("feels_like")
    private double feelsLike;
    private int pressure;
    private int humidity;

    public Main() {
}

    // Getters and setters

    public double getTemp() {
        return temp;
    }

    public void setTemp(double temp) {
        this.temp = temp;
    }

    public double getFeelsLike() {
        return feelsLike;
    }

    public void setFeelsLike(double feelsLike) {
        this.feelsLike = feelsLike;
    }

    public int getPressure() {
        return pressure;
    }

    public void setPressure(int pressure) {
        this.pressure = pressure;
    }

    public int getHumidity() {
        return humidity;
    }

    public void setHumidity(int humidity) {
        this.humidity = humidity;
    }
}
