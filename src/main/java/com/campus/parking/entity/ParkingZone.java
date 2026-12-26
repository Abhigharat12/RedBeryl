package com.campus.parking.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "parking_zones")
public class ParkingZone {
    @Id
    private Long id;

    @Column(nullable = false)
    private String name;

    protected ParkingZone() {}

    public ParkingZone(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
}
