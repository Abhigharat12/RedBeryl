package com.campus.parking.exception;

public class ZoneNotFoundException extends RuntimeException {
    public ZoneNotFoundException(Long zoneId) {
        super("Parking zone " + zoneId + " was not found");
    }
}
