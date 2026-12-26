# Campus Parking Availability

A complete Java 17 + Spring Boot 3 + Maven solution for C01, C02 and C03.

## Requirements
- JDK 17+
- Maven 3.8+

## Run
```bash
mvn clean test
mvn spring-boot:run
```
The default profile uses an in-memory H2 database and loads sample zones automatically.
H2 console: http://localhost:8080/h2-console (JDBC URL `jdbc:h2:mem:parkingdb`, user `sa`, blank password).

## C01 — freeSpot
`FreeSpotCalculator.freeSpot(int capacity, List<Integer> occupied)` returns the available slot numbers in ascending order.
- Capacity must be from 0 through 100000.
- Occupied slot numbers must be between 1 and capacity.
- Duplicate occupied numbers are harmless.
- Invalid capacity or slot numbers produce `IllegalArgumentException`.

Example:
```java
new FreeSpotCalculator().freeSpot(5, List.of(2, 4));
// [1, 3, 5]
```

## C02 — REST API
`GET http://localhost:8080/parking/zones/1/availability`

Example response for seeded full zone:
```json
{"zoneId":1,"zoneName":"A-Block","totalSpaces":3,"freeSpaces":0}
```
- Unknown positive zone ID: HTTP 404.
- Zero/negative ID: HTTP 400.
- Non-numeric ID such as `abc`: HTTP 400.
- Constructor injection is used for `ParkingService`.

Seeded zones:
- 1 / A-Block: 3 spaces, all occupied (full).
- 2 / B-Block: 4 spaces, 2 free.
- 3 / C-Block: no spaces (still returned by the SQL all-zones query).

## C03 — SQL
See `src/main/resources/sql/parking-availability.sql`.
The `LEFT JOIN` ensures zones with no parking spots remain in the result.
`COUNT(ps.id)` counts actual spot rows (not the null placeholder row created by the LEFT JOIN).
The conditional `SUM` counts only unoccupied spots.

Recommended index:
```sql
CREATE INDEX idx_parking_spots_zone_occupied
ON parking_spots(zone_id, occupied);
```
This can help queries that locate a zone's spots and filter/count by occupancy. Validate the benefit with `EXPLAIN ANALYZE` on a realistically sized database; a tiny assessment dataset may not benefit.

## Tests
- `FreeSpotCalculatorTest`: normal case, empty/full capacity, duplicate occupancy and invalid input.
- `ParkingAvailabilityIntegrationTest`: successful full-zone response, missing zone (404), zero ID (400), malformed ID (400), and SQL aggregation including a zone with no spots.
