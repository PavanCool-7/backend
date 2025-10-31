package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity


@Table(name = "POWER_READINGS", 
uniqueConstraints = { @UniqueConstraint(columnNames = {"site_id", "timestamp"}) }
)

public class PowerReading {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "power_seq")
    @SequenceGenerator(name = "power_seq", sequenceName = "power_sequence", allocationSize = 1)
    private Long id;

    @JsonIgnore 
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "site_id", nullable = false)
    private Site site;

    @Column(name = "timestamp")
    
    private LocalDateTime timestamp;
    private double consumption; // e.g., in kWh
    private double load;        // e.g., in kW

    // --- Getters and Setters ---

    
    public Long getId() {
        return id;
    }

    public PowerReading(Long id) {
		super();
		this.id = id;
	}

	public PowerReading() {
		super();
	}

	public PowerReading(Long id, Site site, LocalDateTime timestamp, double consumption, double load) {
		super();
		this.id = id;
		this.site = site;
		this.timestamp = timestamp;
		this.consumption = consumption;
		this.load = load;
	}

	public void setId(Long id) {
        this.id = id;
    }

    public Site getSite() {
        return site;
    }

    public void setSite(Site site) {
        this.site = site;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public double getConsumption() {
        return consumption;
    }

    public void setConsumption(double consumption) {
        this.consumption = consumption;
    }

    public double getLoad() {
        return load;
    }

    public void setLoad(double load) {
        this.load = load;
    }
}