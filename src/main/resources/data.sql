INSERT INTO parking_zones (id, name) VALUES
(1, 'A-Block'),
(2, 'B-Block'),
(3, 'C-Block');

-- Zone 1 is full: 3 of 3 occupied.
INSERT INTO parking_spots (id, zone_id, occupied) VALUES
(101, 1, TRUE),
(102, 1, TRUE),
(103, 1, TRUE);

-- Zone 2 has 4 spaces: 2 occupied and 2 free.
INSERT INTO parking_spots (id, zone_id, occupied) VALUES
(201, 2, TRUE),
(202, 2, FALSE),
(203, 2, TRUE),
(204, 2, FALSE);
-- Zone 3 intentionally has no parking_spots rows.
