package com.campus.parking.service;

import com.campus.parking.dto.ParkingAvailability;
import com.campus.parking.repository.ParkingZoneRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class ParkingService {
    private final ParkingZoneRepository parkingZoneRepository;

    // Constructor injection
    public ParkingService(ParkingZoneRepository parkingZoneRepository) {
        this.parkingZoneRepository = parkingZoneRepository;
    }

    public Optional<ParkingAvailability> getAvailability(Long zoneId) {
        return parkingZoneRepository.findAvailabilityByZoneId(zoneId);
    }
}
