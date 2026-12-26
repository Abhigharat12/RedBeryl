package com.campus.parking.dto;

public record ParkingAvailability(
        Long zoneId,
        String zoneName,
        Long totalSpaces,
        Long freeSpaces
) {}
