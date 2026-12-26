package com.campus.parking.service;

import java.util.ArrayList;
import java.util.List;

public class FreeSpotCalculator {

    public List<Integer> freeSpot(int capacity, List<Integer> occupied) {
        if (capacity < 0 || capacity > 100_000) {
            throw new IllegalArgumentException("capacity must be between 0 and 100000");
        }
        if (occupied == null) {
            throw new IllegalArgumentException("occupied list must not be null");
        }

        boolean[] isOccupied = new boolean[capacity + 1];

        for (Integer slot : occupied) {
            if (slot == null || slot < 1 || slot > capacity) {
                throw new IllegalArgumentException("occupied slot must be between 1 and capacity");
            }
            isOccupied[slot] = true;
        }

        List<Integer> free = new ArrayList<>();
        for (int slot = 1; slot <= capacity; slot++) {
            if (!isOccupied[slot]) {
                free.add(slot);
            }
        }
        return free;
    }
}
