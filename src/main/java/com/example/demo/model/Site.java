//package com.example.demo.model;
//
//import jakarta.persistence.*;
//import org.hibernate.annotations.CreationTimestamp;
//import org.hibernate.annotations.UpdateTimestamp;
//import java.time.LocalDateTime;
//
//@Entity
//@Table(name = "SITES")
//public class Site {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "site_seq")
//    @SequenceGenerator(name = "site_seq", sequenceName = "site_sequence", allocationSize = 1)
//    private Long id;
//
//    private String siteName;
//    private String location;
//    private String status;
//
//    @CreationTimestamp
//    private LocalDateTime createdAt;
//
//    @UpdateTimestamp
//    private LocalDateTime updatedAt;
//
//   
//    public Long getId() {
//        return id;
//    }
//    
//    
//
//    public Site(Long id) {
//		super();
//		this.id = id;
//	}
//
//
//
//	public Site() {
//		super();
//	}
//
//
//
//	public Site(Long id, String siteName, String location, String status, LocalDateTime createdAt,
//			LocalDateTime updatedAt) {
//		super();
//		this.id = id;
//		this.siteName = siteName;
//		this.location = location;
//		this.status = status;
//		this.createdAt = createdAt;
//		this.updatedAt = updatedAt;
//	}
//
//	public void setId(Long id) {
//        this.id = id;
//    }
//
//    public String getSiteName() {
//        return siteName;
//    }
//
//    public void setSiteName(String siteName) {
//        this.siteName = siteName;
//    }
//
//    public String getLocation() {
//        return location;
//    }
//
//    public void setLocation(String location) {
//        this.location = location;
//    }
//
//    public String getStatus() {
//        return status;
//    }
//
//    public void setStatus(String status) {
//        this.status = status;
//    }
//
//    public LocalDateTime getCreatedAt() {
//        return createdAt;
//    }
//
//    public void setCreatedAt(LocalDateTime createdAt) {
//        this.createdAt = createdAt;
//    }
//
//    public LocalDateTime getUpdatedAt() {
//        return updatedAt;
//    }
//
//    public void setUpdatedAt(LocalDateTime updatedAt) {
//        this.updatedAt = updatedAt;
//    }
//}


package com.example.demo.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;
import java.util.ArrayList; // <-- Import ArrayList
import java.util.List;      // <-- Import List

@Entity
@Table(name = "SITES")
public class Site {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "site_seq") // Assuming 'site_sequence' exists in Oracle
    @SequenceGenerator(name = "site_seq", sequenceName = "site_sequence", allocationSize = 1)
    private Long id;

    private String siteName;
    private String location;
    private String status;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    // --- ADD THIS RELATIONSHIP FOR CASCADE DELETE ---
    // One Site can have Many PowerReadings
    @OneToMany(
        mappedBy = "site",              // Links back to the 'site' field in PowerReading entity
        cascade = CascadeType.ALL,      // CRITICAL: Tells JPA to perform operations (like delete) on associated PowerReadings when a Site is deleted.
        orphanRemoval = true,           // CRITICAL: Ensures PowerReadings removed from this list are deleted from the DB.
        fetch = FetchType.LAZY          // Good practice: Don't load all readings unless needed.
    )
    private List<PowerReading> powerReadings = new ArrayList<>(); // Initialize the list
    // -------------------------------------------------

    // --- Constructors (Keep your existing ones) ---
    public Site(Long id) {
        super();
        this.id = id;
    }

    public Site() {
        super();
    }

    // You might want to update this constructor if you need to include powerReadings,
    // but usually, it's managed separately.
    public Site(Long id, String siteName, String location, String status, LocalDateTime createdAt,
            LocalDateTime updatedAt) {
        super();
        this.id = id;
        this.siteName = siteName;
        this.location = location;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // --- Getters and Setters (Keep existing, add for new list) ---
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getSiteName() {
        return siteName;
    }
    public void setSiteName(String siteName) {
        this.siteName = siteName;
    }

    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    // --- Getter and Setter for the new powerReadings list ---
    public List<PowerReading> getPowerReadings() {
        return powerReadings;
    }
    public void setPowerReadings(List<PowerReading> powerReadings) {
        this.powerReadings = powerReadings;
    }
    
}