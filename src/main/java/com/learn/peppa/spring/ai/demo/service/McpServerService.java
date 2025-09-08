package com.learn.peppa.spring.ai.demo.service;

import com.learn.peppa.spring.ai.demo.dto.SpecialtyInfo;
import com.learn.peppa.spring.ai.demo.dto.WeatherInfo;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * MCP Server 服务类
 * 提供天气预报和特产查询功能
 * 
 * @author peppa
 */
@Service
public class McpServerService {
    
    /**
     * 模拟天气数据
     */
    private final Map<String, WeatherInfo> weatherData = new HashMap<>();
    
    /**
     * 模拟特产数据
     */
    private final Map<String, SpecialtyInfo> specialtyData = new HashMap<>();
    
    public McpServerService() {
        initWeatherData();
        initSpecialtyData();
    }
    
    /**
     * 初始化天气数据
     */
    private void initWeatherData() {
        String currentTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        
        weatherData.put("北京", new WeatherInfo("北京", "15°C", "晴", "45%", "3m/s", currentTime));
        weatherData.put("上海", new WeatherInfo("上海", "18°C", "多云", "60%", "2m/s", currentTime));
        weatherData.put("广州", new WeatherInfo("广州", "25°C", "小雨", "80%", "4m/s", currentTime));
        weatherData.put("深圳", new WeatherInfo("深圳", "26°C", "阴", "70%", "3m/s", currentTime));
        weatherData.put("杭州", new WeatherInfo("杭州", "20°C", "晴", "50%", "2m/s", currentTime));
        weatherData.put("成都", new WeatherInfo("成都", "22°C", "雾", "85%", "1m/s", currentTime));
        weatherData.put("西安", new WeatherInfo("西安", "16°C", "晴", "40%", "2m/s", currentTime));
        weatherData.put("武汉", new WeatherInfo("武汉", "19°C", "多云", "55%", "3m/s", currentTime));
        weatherData.put("南京", new WeatherInfo("南京", "17°C", "晴", "48%", "2m/s", currentTime));
        weatherData.put("重庆", new WeatherInfo("重庆", "23°C", "阴", "75%", "2m/s", currentTime));
    }
    
    /**
     * 初始化特产数据
     */
    private void initSpecialtyData() {
        specialtyData.put("北京", new SpecialtyInfo("北京", 
            Arrays.asList("北京烤鸭", "驴打滚", "豌豆黄", "糖葫芦", "炸酱面", "豆汁", "焦圈"), 
            "北京作为首都，有着丰富的美食文化，以宫廷菜和民间小吃闻名", "京菜"));
        
        specialtyData.put("上海", new SpecialtyInfo("上海", 
            Arrays.asList("小笼包", "生煎包", "白切鸡", "糖醋排骨", "蟹粉小笼", "南翔小笼", "本帮菜"), 
            "上海菜以本帮菜为主，口味偏甜，精致细腻", "本帮菜"));
        
        specialtyData.put("广州", new SpecialtyInfo("广州", 
            Arrays.asList("白切鸡", "叉烧包", "虾饺", "肠粉", "双皮奶", "艇仔粥", "煲仔饭"), 
            "广州是粤菜的发源地，以清淡鲜美、制作精细著称", "粤菜"));
        
        specialtyData.put("深圳", new SpecialtyInfo("深圳", 
            Arrays.asList("潮汕牛肉火锅", "客家菜", "海鲜", "茶餐厅", "港式茶点", "沙茶面", "潮汕粿条"), 
            "深圳作为移民城市，汇聚了各地美食，以创新融合为特色", "融合菜"));
        
        specialtyData.put("杭州", new SpecialtyInfo("杭州", 
            Arrays.asList("西湖醋鱼", "东坡肉", "龙井虾仁", "叫花鸡", "片儿川", "西湖莼菜", "宋嫂鱼羹"), 
            "杭州菜属于浙菜，以清淡、鲜嫩、香醇著称", "浙菜"));
        
        specialtyData.put("成都", new SpecialtyInfo("成都", 
            Arrays.asList("麻婆豆腐", "宫保鸡丁", "水煮鱼", "担担面", "钟水饺", "夫妻肺片", "回锅肉"), 
            "成都以川菜闻名，麻辣鲜香，口味浓郁", "川菜"));
        
        specialtyData.put("西安", new SpecialtyInfo("西安", 
            Arrays.asList("肉夹馍", "凉皮", "羊肉泡馍", "胡辣汤", "甑糕", "葫芦鸡", "biangbiang面"), 
            "西安是古都，有着深厚的饮食文化，以面食和牛羊肉为主", "陕菜"));
        
        specialtyData.put("武汉", new SpecialtyInfo("武汉", 
            Arrays.asList("热干面", "鸭脖", "豆皮", "汤包", "武昌鱼", "莲藕排骨汤", "三鲜豆皮"), 
            "武汉菜以湖北菜为主，口味偏重，以热干面最为著名", "鄂菜"));
        
        specialtyData.put("南京", new SpecialtyInfo("南京", 
            Arrays.asList("盐水鸭", "鸭血粉丝汤", "桂花糖芋苗", "南京板鸭", "鸭油烧饼", "金陵烤鸭", "夫子庙小吃"), 
            "南京菜以鸭类菜品闻名，口味清淡，制作精细", "苏菜"));
        
        specialtyData.put("重庆", new SpecialtyInfo("重庆", 
            Arrays.asList("重庆火锅", "重庆小面", "酸辣粉", "毛血旺", "水煮肉片", "辣子鸡", "重庆烤鱼"), 
            "重庆以麻辣火锅闻名，口味重辣重麻，是川菜的重要分支", "渝菜"));
    }
    
    /**
     * 根据地区名称获取天气预报
     * 
     * @param location 地区名称
     * @return 天气信息
     */
    public WeatherInfo getWeatherByLocation(String location) {
        WeatherInfo weather = weatherData.get(location);
        if (weather == null) {
            // 如果没有找到对应地区，返回默认天气信息
            String currentTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            weather = new WeatherInfo(location, "20°C", "晴", "50%", "2m/s", currentTime);
        }
        return weather;
    }
    
    /**
     * 根据地区名称获取特产信息
     * 
     * @param location 地区名称
     * @return 特产信息
     */
    public SpecialtyInfo getSpecialtyByLocation(String location) {
        SpecialtyInfo specialty = specialtyData.get(location);
        if (specialty == null) {
            // 如果没有找到对应地区，返回默认特产信息
            specialty = new SpecialtyInfo(location, 
                Arrays.asList("当地特色美食", "传统小吃", "地方特产"), 
                "该地区有着丰富的地方特色美食文化", "地方菜");
        }
        return specialty;
    }
    
    /**
     * 获取所有支持的地区列表
     * 
     * @return 地区列表
     */
    public List<String> getSupportedLocations() {
        return Arrays.asList("北京", "上海", "广州", "深圳", "杭州", "成都", "西安", "武汉", "南京", "重庆");
    }
}
