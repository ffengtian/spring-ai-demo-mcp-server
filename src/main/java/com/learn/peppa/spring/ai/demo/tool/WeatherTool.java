package com.learn.peppa.spring.ai.demo.tool;

import com.learn.peppa.spring.ai.demo.dto.WeatherInfo;
import com.learn.peppa.spring.ai.demo.service.McpServerService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 天气预报MCP工具
 * 
 * @author peppa
 */
@Component
public class WeatherTool {
    
    @Autowired
    private McpServerService mcpServerService;
    
    /**
     * 根据地区名称获取天气预报
     * 
     * @param location 地区名称，支持的城市包括：北京、上海、广州、深圳、杭州、成都、西安、武汉、南京、重庆
     * @return 天气信息字符串
     */
    @Tool(name = "getWeatherForecast", description = "根据地区名称获取天气预报信息，包括温度、天气状况、湿度、风速等", returnDirect = true)
    public String getWeatherForecast(String location) {
        WeatherInfo weather = mcpServerService.getWeatherByLocation(location);
        
        StringBuilder result = new StringBuilder();
        result.append("=== ").append(weather.getLocation()).append(" 天气预报 ===\n");
        result.append("地区: ").append(weather.getLocation()).append("\n");
        result.append("温度: ").append(weather.getTemperature()).append("\n");
        result.append("天气: ").append(weather.getWeather()).append("\n");
        result.append("湿度: ").append(weather.getHumidity()).append("\n");
        result.append("风速: ").append(weather.getWindSpeed()).append("\n");
        result.append("更新时间: ").append(weather.getUpdateTime()).append("\n");
        
        return result.toString();
    }
    
    /**
     * 获取所有支持天气预报的城市列表
     * 
     * @return 支持的城市列表字符串
     */
    @Tool(name = "getSupportedWeatherCities", description = "获取所有支持天气预报查询的城市列表")
    public String getSupportedWeatherCities() {
        var cities = mcpServerService.getSupportedLocations();
        
        StringBuilder result = new StringBuilder();
        result.append("支持天气预报的城市列表 (共").append(cities.size()).append("个):\n\n");
        
        for (int i = 0; i < cities.size(); i++) {
            result.append(i + 1).append(". ").append(cities.get(i)).append("\n");
        }
        
        return result.toString();
    }
    
    /**
     * 批量获取多个城市的天气预报
     * 
     * @param cities 城市名称列表，用逗号分隔，例如："北京,上海,广州"
     * @return 批量天气信息字符串
     */
    @Tool(name = "getBatchWeatherForecast", description = "批量获取多个城市的天气预报信息")
    public String getBatchWeatherForecast(String cities) {
        String[] cityArray = cities.split(",");
        
        StringBuilder result = new StringBuilder();
        result.append("=== 批量天气预报查询结果 ===\n\n");
        
        for (String city : cityArray) {
            String cityName = city.trim();
            WeatherInfo weather = mcpServerService.getWeatherByLocation(cityName);
            
            result.append("=== ").append(weather.getLocation()).append(" ===\n");
            result.append("温度: ").append(weather.getTemperature()).append("\n");
            result.append("天气: ").append(weather.getWeather()).append("\n");
            result.append("湿度: ").append(weather.getHumidity()).append("\n");
            result.append("风速: ").append(weather.getWindSpeed()).append("\n\n");
        }
        
        return result.toString();
    }
}
