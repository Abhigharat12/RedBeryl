-- Return every zone, including zones that have no parking spaces.
SELECT
    pz.id AS zone_id,
    pz.name AS zone_name,
    COUNT(ps.id) AS total_spaces,
    COALESCE(SUM(CASE WHEN ps.occupied = FALSE THEN 1 ELSE 0 END), 0) AS free_spaces
FROM parking_zones pz
LEFT JOIN parking_spots ps
    ON ps.zone_id = pz.id
GROUP BY pz.id, pz.name
ORDER BY pz.id;

-- Useful index for zone-based occupancy lookups/aggregation.
CREATE INDEX idx_parking_spots_zone_occupied
    ON parking_spots(zone_id, occupied);

-- Check a particular zone (replace 1 with the requested zone ID).
SELECT
    pz.id AS zone_id,
    pz.name AS zone_name,
    COUNT(ps.id) AS total_spaces,
    COALESCE(SUM(CASE WHEN ps.occupied = FALSE THEN 1 ELSE 0 END), 0) AS free_spaces
FROM parking_zones pz
LEFT JOIN parking_spots ps ON ps.zone_id = pz.id
WHERE pz.id = 1
GROUP BY pz.id, pz.name;
