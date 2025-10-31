//package com.example.demo.dto; // Make sure package is correct
//
//public class SiteConsumptionDto {
//    private String siteName;
//    private Double totalConsumption;
//
//    // Constructor needed for the JPA Query
//    public SiteConsumptionDto(String siteName, Double totalConsumption) {
//        this.siteName = siteName;
//        this.totalConsumption = (totalConsumption == null) ? 0.0 : totalConsumption; 
//    }
//
//    // Getters and Setters
//    public String getSiteName() { return siteName; }
//    public void setSiteName(String siteName) { this.siteName = siteName; }
//    public Double getTotalConsumption() { return totalConsumption; }
//    public void setTotalConsumption(Double totalConsumption) { this.totalConsumption = totalConsumption; }
//}

package com.example.demo.dto;

public class SiteConsumptionDto {
    private String siteName;
    private Double totalConsumption;
    private String status; // <-- ADD STATUS FIELD

    // Update Constructor
    public SiteConsumptionDto(String siteName, Double totalConsumption, String status) {
        this.siteName = siteName;
        this.totalConsumption = (totalConsumption == null) ? 0.0 : totalConsumption;
        this.status = status; // <-- ASSIGN STATUS
    }

    // Getters and Setters
    public String getSiteName() { return siteName; }
    public void setSiteName(String siteName) { this.siteName = siteName; }
    public Double getTotalConsumption() { return totalConsumption; }
    public void setTotalConsumption(Double totalConsumption) { this.totalConsumption = totalConsumption; }
    public String getStatus() { return status; } // <-- ADD GETTER/SETTER
    public void setStatus(String status) { this.status = status; }
}