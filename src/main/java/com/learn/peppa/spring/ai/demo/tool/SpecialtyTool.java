package com.learn.peppa.spring.ai.demo.tool;

import com.learn.peppa.spring.ai.demo.dto.SpecialtyInfo;
import com.learn.peppa.spring.ai.demo.service.McpServerService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 特产查询MCP工具
 * 
 * @author peppa
 */
@Component
public class SpecialtyTool {
    
    @Autowired
    private McpServerService mcpServerService;
    
    /**
     * 根据地区名称获取特产信息
     * 
     * @param location 地区名称，支持的城市包括：北京、上海、广州、深圳、杭州、成都、西安、武汉、南京、重庆
     * @return 特产信息字符串
     */
    @Tool(name = "getLocalSpecialty", description = "根据地区名称获取当地特色美食和特产信息，包括特色菜品、菜系分类和美食介绍")
    public String getLocalSpecialty(String location) {
        SpecialtyInfo specialty = mcpServerService.getSpecialtyByLocation(location);
        
        StringBuilder result = new StringBuilder();
        result.append("=== ").append(specialty.getLocation()).append(" 特产美食 ===\n");
        result.append("地区: ").append(specialty.getLocation()).append("\n");
        result.append("菜系: ").append(specialty.getCategory()).append("\n");
        result.append("特色美食:\n");
        
        for (String item : specialty.getSpecialties()) {
            result.append("- ").append(item).append("\n");
        }
        
        result.append("简介: ").append(specialty.getDescription()).append("\n");
        
        return result.toString();
    }
    
    /**
     * 获取所有支持特产查询的城市列表
     * 
     * @return 支持的城市列表字符串
     */
    @Tool(name = "getSupportedSpecialtyCities", description = "获取所有支持特产查询的城市列表")
    public String getSupportedSpecialtyCities() {
        var cities = mcpServerService.getSupportedLocations();
        
        StringBuilder result = new StringBuilder();
        result.append("支持特产查询的城市列表 (共").append(cities.size()).append("个):\n\n");
        
        for (int i = 0; i < cities.size(); i++) {
            result.append(i + 1).append(". ").append(cities.get(i)).append("\n");
        }
        
        return result.toString();
    }
    
    /**
     * 批量获取多个城市的特产信息
     * 
     * @param cities 城市名称列表，用逗号分隔，例如："北京,上海,广州"
     * @return 批量特产信息字符串
     */
    @Tool(name = "getBatchLocalSpecialty", description = "批量获取多个城市的特产美食信息")
    public String getBatchLocalSpecialty(String cities) {
        String[] cityArray = cities.split(",");
        
        StringBuilder result = new StringBuilder();
        result.append("=== 批量特产查询结果 ===\n\n");
        
        for (String city : cityArray) {
            String cityName = city.trim();
            SpecialtyInfo specialty = mcpServerService.getSpecialtyByLocation(cityName);
            
            result.append("=== ").append(specialty.getLocation()).append(" ===\n");
            result.append("菜系: ").append(specialty.getCategory()).append("\n");
            result.append("特色美食: ");
            
            for (int i = 0; i < specialty.getSpecialties().size(); i++) {
                result.append(specialty.getSpecialties().get(i));
                if (i < specialty.getSpecialties().size() - 1) {
                    result.append("、");
                }
            }
            result.append("\n");
            result.append("简介: ").append(specialty.getDescription()).append("\n\n");
        }
        
        return result.toString();
    }
    
    /**
     * 根据菜系查询相关城市
     * 
     * @param category 菜系名称，例如："川菜"、"粤菜"、"京菜"等
     * @return 相关城市列表字符串
     */
    @Tool(name = "getCitiesByCategory", description = "根据菜系名称查询相关城市，例如：川菜、粤菜、京菜、浙菜等")
    public String getCitiesByCategory(String category) {
        var cities = mcpServerService.getSupportedLocations();
        
        StringBuilder result = new StringBuilder();
        result.append("=== ").append(category).append(" 相关城市 ===\n\n");
        
        boolean found = false;
        for (String city : cities) {
            SpecialtyInfo specialty = mcpServerService.getSpecialtyByLocation(city);
            if (specialty.getCategory().contains(category)) {
                result.append("- ").append(city).append(" (").append(specialty.getCategory()).append(")\n");
                found = true;
            }
        }
        
        if (!found) {
            result.append("未找到相关菜系的城市，请检查菜系名称是否正确。\n");
            result.append("支持的菜系包括：川菜、粤菜、京菜、浙菜、陕菜、鄂菜、苏菜、渝菜、本帮菜、融合菜等。\n");
        }
        
        return result.toString();
    }
}
