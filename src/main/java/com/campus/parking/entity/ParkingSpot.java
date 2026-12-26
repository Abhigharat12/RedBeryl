package com.campus.parking.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "parking_spots")
public class ParkingSpot {
    @Id
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "zone_id", nullable = false)
    private ParkingZone zone;

    @Column(nullable = false)
    private boolean occupied;

    protected ParkingSpot() {}

    public ParkingSpot(Long id, ParkingZone zone, boolean occupied) {
        this.id = id;
        this.zone = zone;
        this.occupied = occupied;
    }

    public Long getId() { return id; }
    public ParkingZone getZone() { return zone; }
    public boolean isOccupied() { return occupied; }
}
