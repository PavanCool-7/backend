package com.example.demo.dto;

// Holds the simple count/sum metrics
public class CoreMetricsDto {
    private Double totalConsumption;
    private Double totalLoad; // Representing overall peak load for simplicity
    private long activeSites;
    private long inactiveSites;
    private long maintenanceSites;

    // Getters and Setters
    public Double getTotalConsumption() { return totalConsumption; }
    public void setTotalConsumption(Double totalConsumption) { this.totalConsumption = totalConsumption; }
    public Double getTotalLoad() { return totalLoad; }
    public void setTotalLoad(Double totalLoad) { this.totalLoad = totalLoad; }
    public long getActiveSites() { return activeSites; }
    public void setActiveSites(long activeSites) { this.activeSites = activeSites; }
    public long getInactiveSites() { return inactiveSites; }
    public void setInactiveSites(long inactiveSites) { this.inactiveSites = inactiveSites; }
    public long getMaintenanceSites() { return maintenanceSites; }
    public void setMaintenanceSites(long maintenanceSites) { this.maintenanceSites = maintenanceSites; }
}