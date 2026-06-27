package com.example.parkingmanagement.repository;

import com.example.parkingmanagement.model.dto.response.ZoneResponse;
import com.example.parkingmanagement.model.dto.response.ZoneStatisticsResponse;
import com.example.parkingmanagement.model.entity.Zone;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ZoneRepository extends JpaRepository<Zone, Long> {

    boolean existsByName(@NotBlank String name);

    @Query("""
            SELECT new com.example.parkingmanagement.model.dto.response.ZoneResponse(z.id, z.name, z.capacity, z.occupiedSpots) 
            FROM Zone z
            WHERE LOWER(z.name) LIKE LOWER(CONCAT('%', :keyword, '%')) 
                        """)
    Page<ZoneResponse> findAllByKeyword(String keyword, Pageable pageable);

    @Query("""
SELECT new com.example.parkingmanagement.model.dto.response.ZoneStatisticsResponse(z.id, z.name, z.capacity, z.occupiedSpots)
FROM Zone z""")
    List<ZoneStatisticsResponse> getZoneStatsV2();
}
