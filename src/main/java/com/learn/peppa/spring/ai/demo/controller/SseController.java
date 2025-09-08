package com.learn.peppa.spring.ai.demo.controller;

import com.learn.peppa.spring.ai.demo.tool.SpecialtyTool;
import com.learn.peppa.spring.ai.demo.tool.WeatherTool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * SSE流式响应控制器
 * 
 * @author peppa
 */
@RestController
@RequestMapping("/api/sse")
@CrossOrigin(origins = "*")
public class SseController {
    
    @Autowired
    private WeatherTool weatherTool;
    
    @Autowired
    private SpecialtyTool specialtyTool;
    
    /**
     * SSE流式天气查询
     * 
     * @param location 地区名称
     * @return SSE流
     */
    @GetMapping(value = "/weather/{location}", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> streamWeather(@PathVariable String location) {
        String response = weatherTool.getWeatherForecast(location);
        
        return Flux.fromArray(response.split(""))
                .delayElements(Duration.ofMillis(50))
                .map(character -> "data: " + character + "\n\n");
    }
    
    /**
     * SSE流式特产查询
     * 
     * @param location 地区名称
     * @return SSE流
     */
    @GetMapping(value = "/specialty/{location}", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> streamSpecialty(@PathVariable String location) {
        String response = specialtyTool.getLocalSpecialty(location);
        
        return Flux.fromArray(response.split(""))
                .delayElements(Duration.ofMillis(50))
                .map(character -> "data: " + character + "\n\n");
    }
    
    /**
     * SSE流式服务器状态
     * 
     * @return SSE流
     */
    @GetMapping(value = "/status", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> streamStatus() {
        return Flux.interval(Duration.ofSeconds(1))
                .map(tick -> {
                    String currentTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                    String status = String.format("data: MCP Server 运行正常 - %s (运行时间: %d秒)\n\n", 
                            currentTime, tick);
                    return status;
                })
                .take(Duration.ofMinutes(1)); // 运行1分钟后停止
    }
    
    /**
     * SSE流式批量天气查询
     * 
     * @param locations 地区名称列表（逗号分隔）
     * @return SSE流
     */
    @GetMapping(value = "/weather/batch", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> streamBatchWeather(@RequestParam String locations) {
        String response = weatherTool.getBatchWeatherForecast(locations);
        
        return Flux.fromArray(response.split(""))
                .delayElements(Duration.ofMillis(30))
                .map(character -> "data: " + character + "\n\n");
    }
    
    /**
     * SSE流式批量特产查询
     * 
     * @param locations 地区名称列表（逗号分隔）
     * @return SSE流
     */
    @GetMapping(value = "/specialty/batch", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> streamBatchSpecialty(@RequestParam String locations) {
        String response = specialtyTool.getBatchLocalSpecialty(locations);
        
        return Flux.fromArray(response.split(""))
                .delayElements(Duration.ofMillis(30))
                .map(character -> "data: " + character + "\n\n");
    }
}
