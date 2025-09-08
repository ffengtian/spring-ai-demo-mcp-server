package com.learn.peppa.spring.ai.demo.controller;

import com.learn.peppa.spring.ai.demo.tool.SpecialtyTool;
import com.learn.peppa.spring.ai.demo.tool.WeatherTool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * MCP工具测试控制器
 * 
 * @author peppa
 */
@RestController
@RequestMapping("/api/test")
@CrossOrigin(origins = "*")
public class TestController {
    
    @Autowired
    private WeatherTool weatherTool;
    
    @Autowired
    private SpecialtyTool specialtyTool;
    
    /**
     * 测试天气查询工具
     */
    @GetMapping("/weather/{location}")
    public String testWeatherTool(@PathVariable String location) {
        return weatherTool.getWeatherForecast(location);
    }
    
    /**
     * 测试特产查询工具
     */
    @GetMapping("/specialty/{location}")
    public String testSpecialtyTool(@PathVariable String location) {
        return specialtyTool.getLocalSpecialty(location);
    }
    
    /**
     * 测试批量天气查询工具
     */
    @GetMapping("/weather/batch")
    public String testBatchWeatherTool(@RequestParam String cities) {
        return weatherTool.getBatchWeatherForecast(cities);
    }
    
    /**
     * 测试批量特产查询工具
     */
    @GetMapping("/specialty/batch")
    public String testBatchSpecialtyTool(@RequestParam String cities) {
        return specialtyTool.getBatchLocalSpecialty(cities);
    }
    
    /**
     * 测试菜系查询工具
     */
    @GetMapping("/category/{category}")
    public String testCategoryTool(@PathVariable String category) {
        return specialtyTool.getCitiesByCategory(category);
    }
    
    /**
     * 获取支持的城市列表
     */
    @GetMapping("/cities")
    public String getSupportedCities() {
        return weatherTool.getSupportedWeatherCities();
    }
}
