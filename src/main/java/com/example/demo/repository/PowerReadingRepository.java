package com.example.demo.repository;

import com.example.demo.model.PowerReading;
import com.example.demo.dto.SiteConsumptionDto; // Import the DTO
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query; // Import Query
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface PowerReadingRepository extends JpaRepository<PowerReading, Long> {

    List<PowerReading> findBySiteIdOrderByTimestampAsc(Long siteId);
    @Query("SELECT new com.example.demo.dto.SiteConsumptionDto(s.siteName, SUM(pr.consumption), s.status) " +
            "FROM PowerReading pr JOIN pr.site s " +
            "GROUP BY s.siteName, s.status") 
     List<SiteConsumptionDto> getTotalConsumptionPerSite();
    
    @Query("SELECT SUM(pr.consumption) FROM PowerReading pr")
    Optional<Double> findTotalConsumption();

    // Overall Peak Load (Max load value across all readings)
    @Query("SELECT MAX(pr.load) FROM PowerReading pr")
    Optional<Double> findOverallPeakLoad();

    // Average Consumption (Avg across all readings)
    @Query("SELECT AVG(pr.consumption) FROM PowerReading pr")
    Optional<Double> findAverageConsumption();

    // Find the single reading with the highest load to get the peak time
    Optional<PowerReading> findTopByOrderByLoadDesc();
}