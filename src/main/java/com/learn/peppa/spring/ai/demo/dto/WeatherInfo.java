package com.learn.peppa.spring.ai.demo.dto;

/**
 * 天气信息DTO
 * 
 * @author peppa
 */
public class WeatherInfo {
    
    private String location;
    private String temperature;
    private String weather;
    private String humidity;
    private String windSpeed;
    private String updateTime;
    
    public WeatherInfo() {
    }
    
    public WeatherInfo(String location, String temperature, String weather, String humidity, String windSpeed, String updateTime) {
        this.location = location;
        this.temperature = temperature;
        this.weather = weather;
        this.humidity = humidity;
        this.windSpeed = windSpeed;
        this.updateTime = updateTime;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public String getTemperature() {
        return temperature;
    }
    
    public void setTemperature(String temperature) {
        this.temperature = temperature;
    }
    
    public String getWeather() {
        return weather;
    }
    
    public void setWeather(String weather) {
        this.weather = weather;
    }
    
    public String getHumidity() {
        return humidity;
    }
    
    public void setHumidity(String humidity) {
        this.humidity = humidity;
    }
    
    public String getWindSpeed() {
        return windSpeed;
    }
    
    public void setWindSpeed(String windSpeed) {
        this.windSpeed = windSpeed;
    }
    
    public String getUpdateTime() {
        return updateTime;
    }
    
    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }
}
