package com.learn.peppa.spring.ai.demo.controller;

import com.learn.peppa.spring.ai.demo.tool.SpecialtyTool;
import com.learn.peppa.spring.ai.demo.tool.WeatherTool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * MCP HTTP 控制器
 * 提供MCP协议的HTTP接口
 * 
 * @author peppa
 */
@RestController
@RequestMapping("/mcp")
@CrossOrigin(origins = "*")
public class McpHttpController {
    
    @Autowired
    private WeatherTool weatherTool;
    
    @Autowired
    private SpecialtyTool specialtyTool;
    
    /**
     * 获取工具列表
     */
    @PostMapping("/tools/list")
    public Map<String, Object> listTools(@RequestBody Map<String, Object> request) {
        Map<String, Object> response = new HashMap<>();
        response.put("jsonrpc", "2.0");
        response.put("id", request.get("id"));
        
        Map<String, Object> result = new HashMap<>();
        result.put("tools", new Object[]{
            createToolInfo("getWeatherForecast", "根据地区名称获取天气预报信息", 
                new String[]{"location"}, "string"),
            createToolInfo("getLocalSpecialty", "根据地区名称获取当地特色美食和特产信息", 
                new String[]{"location"}, "string"),
            createToolInfo("getBatchWeatherForecast", "批量获取多个城市的天气预报信息", 
                new String[]{"cities"}, "string"),
            createToolInfo("getBatchLocalSpecialty", "批量获取多个城市的特产美食信息", 
                new String[]{"cities"}, "string"),
            createToolInfo("getCitiesByCategory", "根据菜系名称查询相关城市", 
                new String[]{"category"}, "string")
        });
        
        response.put("result", result);
        return response;
    }
    
    /**
     * 调用工具
     */
    @PostMapping("/tools/call")
    public Map<String, Object> callTool(@RequestBody Map<String, Object> request) {
        Map<String, Object> response = new HashMap<>();
        response.put("jsonrpc", "2.0");
        response.put("id", request.get("id"));
        
        try {
            @SuppressWarnings("unchecked")
            Map<String, Object> params = (Map<String, Object>) request.get("params");
            String toolName = (String) params.get("name");
            @SuppressWarnings("unchecked")
            Map<String, Object> arguments = (Map<String, Object>) params.get("arguments");
            
            String result = executeTool(toolName, arguments);
            
            Map<String, Object> resultMap = new HashMap<>();
            resultMap.put("content", new Object[]{
                Map.of("type", "text", "text", result)
            });
            response.put("result", resultMap);
            
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("code", -32603);
            error.put("message", "Internal error: " + e.getMessage());
            response.put("error", error);
        }
        
        return response;
    }
    
    /**
     * 执行工具方法
     */
    private String executeTool(String toolName, Map<String, Object> arguments) {
        switch (toolName) {
            case "getWeatherForecast":
                return weatherTool.getWeatherForecast((String) arguments.get("location"));
            case "getLocalSpecialty":
                return specialtyTool.getLocalSpecialty((String) arguments.get("location"));
            case "getBatchWeatherForecast":
                return weatherTool.getBatchWeatherForecast((String) arguments.get("cities"));
            case "getBatchLocalSpecialty":
                return specialtyTool.getBatchLocalSpecialty((String) arguments.get("cities"));
            case "getCitiesByCategory":
                return specialtyTool.getCitiesByCategory((String) arguments.get("category"));
            default:
                throw new IllegalArgumentException("Unknown tool: " + toolName);
        }
    }
    
    /**
     * 创建工具信息
     */
    private Map<String, Object> createToolInfo(String name, String description, String[] parameters, String returnType) {
        Map<String, Object> tool = new HashMap<>();
        tool.put("name", name);
        tool.put("description", description);
        
        Map<String, Object> inputSchema = new HashMap<>();
        inputSchema.put("type", "object");
        
        Map<String, Object> properties = new HashMap<>();
        for (String param : parameters) {
            Map<String, Object> paramSchema = new HashMap<>();
            paramSchema.put("type", "string");
            paramSchema.put("description", "参数: " + param);
            properties.put(param, paramSchema);
        }
        inputSchema.put("properties", properties);
        
        tool.put("inputSchema", inputSchema);
        return tool;
    }
}
