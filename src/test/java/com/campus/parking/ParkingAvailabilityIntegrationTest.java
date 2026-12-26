package com.campus.parking;

import com.campus.parking.dto.ParkingAvailability;
import com.campus.parking.repository.ParkingZoneRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ParkingAvailabilityIntegrationTest {

    @Autowired private MockMvc mockMvc;
    @Autowired private ParkingZoneRepository repository;

    @Test
    void returnsAvailabilityForFullZone() throws Exception {
        mockMvc.perform(get("/parking/zones/1/availability"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.zoneId").value(1))
                .andExpect(jsonPath("$.zoneName").value("A-Block"))
                .andExpect(jsonPath("$.totalSpaces").value(3))
                .andExpect(jsonPath("$.freeSpaces").value(0));
    }

    @Test
    void returns404WhenZoneDoesNotExist() throws Exception {
        mockMvc.perform(get("/parking/zones/999/availability"))
                .andExpect(status().isNotFound());
    }

    @Test
    void returns400WhenZoneIdIsNotPositive() throws Exception {
        mockMvc.perform(get("/parking/zones/0/availability"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void returns400WhenZoneIdIsMalformed() throws Exception {
        mockMvc.perform(get("/parking/zones/abc/availability"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void sqlAggregationIncludesFullAndEmptyZones() {
        List<ParkingAvailability> rows = repository.findAvailabilityForAllZones();

        ParkingAvailability fullZone = rows.stream()
                .filter(row -> row.zoneId().equals(1L))
                .findFirst().orElseThrow();

        ParkingAvailability emptyZone = rows.stream()
                .filter(row -> row.zoneId().equals(3L))
                .findFirst().orElseThrow();

        assertEquals(3L, fullZone.totalSpaces());
        assertEquals(0L, fullZone.freeSpaces()); // assertion for a full zone

        assertEquals(0L, emptyZone.totalSpaces());
        assertEquals(0L, emptyZone.freeSpaces()); // LEFT JOIN preserves empty zone
    }
}
