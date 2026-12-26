package com.campus.parking.controller;

import com.campus.parking.dto.ParkingAvailability;
import com.campus.parking.exception.ZoneNotFoundException;
import com.campus.parking.service.ParkingService;
import jakarta.validation.constraints.Positive;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

// @Controller
// @RequestBody
@RestController
@RequestMapping("/parking/zones")
@Validated
public class ParkingController {
    private final ParkingService parkingService;

    public ParkingController(ParkingService parkingService) {
        this.parkingService = parkingService;
    }

    @GetMapping("/{zoneId}/availability")
    public ParkingAvailability getAvailability(@PathVariable @Positive(message = "zoneId must be positive") Long zoneId) {
        return parkingService.getAvailability(zoneId).orElseThrow(() -> new ZoneNotFoundException(zoneId));
    }
}
