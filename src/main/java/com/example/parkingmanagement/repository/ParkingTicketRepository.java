package com.example.parkingmanagement.repository;

import com.example.parkingmanagement.model.dto.response.TicketResponse;
import com.example.parkingmanagement.model.dto.response.TicketSummaryResponse;
import com.example.parkingmanagement.model.entity.ParkingTicket;
import com.example.parkingmanagement.model.entity.Vehicle;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ParkingTicketRepository extends JpaRepository<ParkingTicket, Long> {
    boolean existsByVehicleIdAndCheckOutTimeIsNull(Long id);
    Optional<ParkingTicket> findByVehicleIdAndCheckOutTimeIsNull(Long vehicleId);

    @Query("""
        SELECT new com.example.parkingmanagement.model.dto.response.TicketSummaryResponse(p.id, p.vehicle.licensePlate, p.zone.name, p.checkInTime, p.checkOutTime)
        FROM ParkingTicket p    
        WHERE p.checkInTime >= :start
        AND p.checkInTime < :end""")
    List<TicketSummaryResponse> findParkingTicketsToday(@Param("start") LocalDateTime start, @Param("end") LocalDateTime end);

    @Query("""
        SELECT new com.example.parkingmanagement.model.dto.response.TicketResponse(p.id, p.vehicle.licensePlate, p.zone.name, p.checkInTime, p.checkOutTime)
        FROM ParkingTicket p
        WHERE (:licensePlate = '' OR LOWER(p.vehicle.licensePlate) LIKE LOWER(CONCAT('%', :licensePlate, '%')))
        AND p.checkInTime >= :from
        AND p.checkInTime <= :to""")
    Page<TicketResponse> getHistory(@Param("licensePlate") String licensePlate, @Param("from") LocalDateTime fromDate, @Param("to") LocalDateTime toDate, Pageable pageable);

    @Query("""
            SELECT new com.example.parkingmanagement.model.dto.response.TicketResponse(p.id, p.vehicle.licensePlate, p.zone.name, p.checkInTime, p.checkOutTime)
            FROM ParkingTicket p
            WHERE LOWER(p.vehicle.licensePlate) LIKE LOWER(CONCAT('%', :keyword, '%')) 
            """)
    Page<TicketResponse> findAllByKeyword(String keyword, Pageable pageable);
}
