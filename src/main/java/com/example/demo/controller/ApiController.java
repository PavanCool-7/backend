//package com.example.demo.controller;
//
//import com.example.demo.dto.SiteConsumptionDto;
//import com.example.demo.model.PowerReading;
//import com.example.demo.model.Site;
//import com.example.demo.repository.PowerReadingRepository;
//import com.example.demo.repository.SiteRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api")
//@CrossOrigin(origins = "http://localhost:4200") 
//public class ApiController {
//
//    @Autowired
//    private SiteRepository siteRepository;
//
//    @Autowired
//    private PowerReadingRepository powerReadingRepository;
//
//    @GetMapping("/sites")
//    public List<Site> getAllSites() {
//    	return siteRepository.findAllByOrderByIdAsc();
//      
//    }
//
//    @PostMapping("/sites")
//    public Site createSite(@RequestBody Site site) {
//        return siteRepository.save(site);
//    }
//
//    /**
//     * GET http://localhost:8080/api/sites/{id}/power-readings
//     * THE FIX: Changed @PathVariable Long id to @PathVariable("id") Long id
//     */
//    @GetMapping("/sites/{id}/power-readings")
//    public List<PowerReading> getReadingsForSite(@PathVariable("id") Long id) {
//        return powerReadingRepository.findBySiteIdOrderByTimestampAsc(id);
//    }
//    
//    /**
//     * POST http://localhost:8080/api/sites/{siteId}/power-readings
//     * THE FIX: Changed @PathVariable Long siteId to @PathVariable("siteId") Long siteId
//     */
//    @PostMapping("/sites/{siteId}/power-readings")
//    public List<PowerReading> addPowerReadings(
//            @PathVariable("siteId") Long siteId, 
//            @RequestBody List<PowerReading> readings) {
//        
//        Site site = siteRepository.findById(siteId)
//                .orElseThrow(() -> new RuntimeException("Site not found with id: " + siteId));
//
//        for (PowerReading reading : readings) {
//            reading.setSite(site);
//        }
//
//        return powerReadingRepository.saveAll(readings);
//    }
//    
//    @GetMapping("/analytics/total-consumption")
//    public List<SiteConsumptionDto> getTotalConsumptionReport() {
//        return powerReadingRepository.getTotalConsumptionPerSite();
//    }
//    
//    
//}


//?????/////////////////////////////////////////////////////////////////

package com.example.demo.controller;

import com.example.demo.dto.SiteConsumptionDto;
import com.example.demo.model.PowerReading;
import com.example.demo.model.Site;
import com.example.demo.repository.PowerReadingRepository;
import com.example.demo.repository.SiteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// --- Imports for new analytics ---
import com.example.demo.dto.CoreMetricsDto;
import com.example.demo.dto.PerformanceMetricsDto;
import com.example.demo.service.AnalyticsService;
// ---------------------------------

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200") 
public class ApiController {

    @Autowired
    private SiteRepository siteRepository;

    @Autowired
    private PowerReadingRepository powerReadingRepository;

    // --- Inject the new AnalyticsService ---
    @Autowired
    private AnalyticsService analyticsService;
    // ---------------------------------------

    @GetMapping("/sites")
    public List<Site> getAllSites() {
        return siteRepository.findAllByOrderByIdAsc();
    }

    @PostMapping("/sites")
    public Site createSite(@RequestBody Site site) {
        return siteRepository.save(site);
    }

    @GetMapping("/sites/{id}/power-readings")
    public List<PowerReading> getReadingsForSite(@PathVariable("id") Long id) {
        return powerReadingRepository.findBySiteIdOrderByTimestampAsc(id);
    }
    
    @PostMapping("/sites/{siteId}/power-readings")
    public List<PowerReading> addPowerReadings(
            @PathVariable("siteId") Long siteId, 
            @RequestBody List<PowerReading> readings) {
        
        Site site = siteRepository.findById(siteId)
                .orElseThrow(() -> new RuntimeException("Site not found with id: " + siteId));

        for (PowerReading reading : readings) {
            reading.setSite(site);
        }

        return powerReadingRepository.saveAll(readings);
    }
    
    @GetMapping("/analytics/total-consumption")
    public List<SiteConsumptionDto> getTotalConsumptionReport() {
        return powerReadingRepository.getTotalConsumptionPerSite();
    }
    
    @PutMapping("/sites/{id}/status")
    public ResponseEntity<Site> updateSiteStatus(@PathVariable("id") Long id, @RequestBody String newStatus) {
        return siteRepository.findById(id)
            .map(site -> {
                site.setStatus(newStatus); 
                Site updatedSite = siteRepository.save(site);
                return ResponseEntity.ok(updatedSite);
            })
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/sites/{id}")
    public ResponseEntity<Site> getSiteById(@PathVariable("id") Long id) {
        return siteRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
   
    @DeleteMapping("/sites/{id}")
    public ResponseEntity<Void> deleteSite(@PathVariable("id") Long id) {
        return siteRepository.findById(id)
                .map(site -> {
                    siteRepository.delete(site);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    
    // --- NEW ENDPOINT FOR CORE METRICS ---
    @GetMapping("/analytics/core-metrics")
    public CoreMetricsDto getCoreMetrics() {
        return analyticsService.getCoreMetrics();
    }
    // ------------------------------------

    // --- NEW ENDPOINT FOR PERFORMANCE METRICS ---
    @GetMapping("/analytics/performance-trends")
    public PerformanceMetricsDto getPerformanceMetrics() {
        return analyticsService.getPerformanceMetrics();
    }
    // -----------------------------------------
}//}