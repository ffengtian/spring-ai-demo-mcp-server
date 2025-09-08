package com.learn.peppa.spring.ai.demo.dto;

import java.util.List;

/**
 * 特产信息DTO
 * 
 * @author peppa
 */
public class SpecialtyInfo {
    
    private String location;
    private List<String> specialties;
    private String description;
    private String category;
    
    public SpecialtyInfo() {
    }
    
    public SpecialtyInfo(String location, List<String> specialties, String description, String category) {
        this.location = location;
        this.specialties = specialties;
        this.description = description;
        this.category = category;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public List<String> getSpecialties() {
        return specialties;
    }
    
    public void setSpecialties(List<String> specialties) {
        this.specialties = specialties;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
}
