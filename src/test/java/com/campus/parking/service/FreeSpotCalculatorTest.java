package com.campus.parking.service;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class FreeSpotCalculatorTest {
    private final FreeSpotCalculator calculator = new FreeSpotCalculator();

    @Test
    void returnsUnoccupiedSlotsInAscendingOrder() {
        assertEquals(List.of(1, 3, 5), calculator.freeSpot(5, List.of(2, 4)));
    }

    @Test
    void returnsEmptyListWhenEverySlotIsOccupied() {
        assertEquals(List.of(), calculator.freeSpot(3, List.of(1, 2, 3)));
    }

    @Test
    void returnsAllSlotsWhenNoSlotIsOccupied() {
        assertEquals(List.of(1, 2, 3), calculator.freeSpot(3, List.of()));
    }

    @Test
    void duplicateOccupiedNumbersDoNotChangeResult() {
        assertEquals(List.of(1, 3), calculator.freeSpot(3, List.of(2, 2)));
    }

    @Test
    void capacityZeroHasNoAvailableSlots() {
        assertEquals(List.of(), calculator.freeSpot(0, List.of()));
    }

    @Test
    void rejectsInvalidOccupiedSlot() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.freeSpot(3, List.of(4)));
    }

    @Test
    void rejectsCapacityAboveLimit() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.freeSpot(100001, List.of()));
    }
}
