package com.campus.parking.repository;

import com.campus.parking.dto.ParkingAvailability;
import com.campus.parking.entity.ParkingZone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;

public interface ParkingZoneRepository extends JpaRepository<ParkingZone, Long> {

    @Query("""
        select new com.campus.parking.dto.ParkingAvailability(
            z.id,
            z.name,
            count(s.id),
            coalesce(sum(case when s.occupied = false then 1L else 0L end), 0L)
        )
        from ParkingZone z
        left join ParkingSpot s on s.zone = z
        where z.id = :zoneId
        group by z.id, z.name
        """)
    Optional<ParkingAvailability> findAvailabilityByZoneId(Long zoneId);

    @Query("""
        select new com.campus.parking.dto.ParkingAvailability(
            z.id,
            z.name,
            count(s.id),
            coalesce(sum(case when s.occupied = false then 1L else 0L end), 0L)
        )
        from ParkingZone z
        left join ParkingSpot s on s.zone = z
        group by z.id, z.name
        order by z.id
        """)
    List<ParkingAvailability> findAvailabilityForAllZones();
}
