package com.example.demo.service;

import com.example.demo.dto.CoreMetricsDto;
import com.example.demo.dto.PerformanceMetricsDto;
import com.example.demo.dto.SiteConsumptionDto;
import com.example.demo.model.PowerReading;
import com.example.demo.repository.PowerReadingRepository;
import com.example.demo.repository.SiteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class AnalyticsService {

    @Autowired
    private SiteRepository siteRepository;

    @Autowired
    private PowerReadingRepository powerReadingRepository;

    public CoreMetricsDto getCoreMetrics() {
        CoreMetricsDto metrics = new CoreMetricsDto();

        metrics.setTotalConsumption(powerReadingRepository.findTotalConsumption().orElse(0.0));
        metrics.setTotalLoad(powerReadingRepository.findOverallPeakLoad().orElse(0.0)); // Overall Peak Load
        metrics.setActiveSites(siteRepository.countByStatus("active"));
        metrics.setInactiveSites(siteRepository.countByStatus("inactive"));
        metrics.setMaintenanceSites(siteRepository.countByStatus("maintenance"));

        return metrics;
    }

    public PerformanceMetricsDto getPerformanceMetrics() {
        PerformanceMetricsDto metrics = new PerformanceMetricsDto();

        // Calculate Average Consumption
        metrics.setAverageConsumption(powerReadingRepository.findAverageConsumption().orElse(0.0));

        // Find Peak Load Time
        Optional<PowerReading> peakReading = powerReadingRepository.findTopByOrderByLoadDesc();
        peakReading.ifPresent(reading -> metrics.setPeakLoadTime(reading.getTimestamp()));

        // Calculate Top Consuming and Lowest Load Sites
        List<SiteConsumptionDto> consumptionPerSite = powerReadingRepository.getTotalConsumptionPerSite();

        // Find Top Consuming Site
        Optional<SiteConsumptionDto> topSite = consumptionPerSite.stream()
                .max(Comparator.comparing(SiteConsumptionDto::getTotalConsumption));
        topSite.ifPresent(site -> metrics.setTopConsumingSite(site.getSiteName()));

        // Find Lowest Load Site (using total consumption as a proxy, needs refinement if peak load per site is required)
        // For simplicity, let's find the one with the lowest total consumption here.
        // A more accurate "Lowest Load Site" might require calculating peak load per site first.
        Optional<SiteConsumptionDto> bottomSite = consumptionPerSite.stream()
                 .filter(s -> s.getTotalConsumption() > 0) // Exclude sites with 0 consumption
                .min(Comparator.comparing(SiteConsumptionDto::getTotalConsumption));
        bottomSite.ifPresent(site -> metrics.setLowestLoadSite(site.getSiteName())); // Using lowest consumption as proxy

        return metrics;
    }
}