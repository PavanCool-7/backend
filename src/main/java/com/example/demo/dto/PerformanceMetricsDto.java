package com.example.demo.dto;

import java.time.LocalDateTime;

// Holds the trend/performance metrics
public class PerformanceMetricsDto {
    private String topConsumingSite;
    private String lowestLoadSite; // Site with lowest peak load
    private Double averageConsumption;
    private LocalDateTime peakLoadTime;

    // Getters and Setters
    public String getTopConsumingSite() { return topConsumingSite; }
    public void setTopConsumingSite(String topConsumingSite) { this.topConsumingSite = topConsumingSite; }
    public String getLowestLoadSite() { return lowestLoadSite; }
    public void setLowestLoadSite(String lowestLoadSite) { this.lowestLoadSite = lowestLoadSite; }
    public Double getAverageConsumption() { return averageConsumption; }
    public void setAverageConsumption(Double averageConsumption) { this.averageConsumption = averageConsumption; }
    public LocalDateTime getPeakLoadTime() { return peakLoadTime; }
    public void setPeakLoadTime(LocalDateTime peakLoadTime) { this.peakLoadTime = peakLoadTime; }
}