package com.example.parkingmanagement.service.impl;

import com.example.parkingmanagement.exception.ResourceNotFoundException;
import com.example.parkingmanagement.model.dto.request.TicketCreateRequest;
import com.example.parkingmanagement.model.dto.response.PageResponse;
import com.example.parkingmanagement.model.dto.response.TicketResponse;
import com.example.parkingmanagement.model.dto.response.TicketSummaryResponse;
import com.example.parkingmanagement.model.dto.response.VehicleResponse;
import com.example.parkingmanagement.model.entity.ParkingTicket;
import com.example.parkingmanagement.model.entity.Vehicle;
import com.example.parkingmanagement.model.entity.Zone;
import com.example.parkingmanagement.repository.ParkingTicketRepository;
import com.example.parkingmanagement.repository.VehicleRepository;
import com.example.parkingmanagement.repository.ZoneRepository;
import com.example.parkingmanagement.service.ParkingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

@Service
public class ParkingServiceImpl implements ParkingService {
    @Autowired
    private ParkingTicketRepository parkingTicketRepository;
    @Autowired
    private VehicleRepository vehicleRepository;
    @Autowired
    private ZoneRepository zoneRepository;

    @Transactional
    @Override
    public TicketResponse checkIn(TicketCreateRequest request) {
        // kiem tra vehicle
        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId()).orElseThrow(() -> new ResourceNotFoundException("Vehicle Not Found"));
        // kiem tra zone
        Zone zone = zoneRepository.findById(request.getZoneId()).orElseThrow(() -> new ResourceNotFoundException("Zone Not Found"));
        // kiem tra cho con khong
        if(zone.getOccupiedSpots() >= zone.getCapacity()) {
            throw new IllegalArgumentException("Zone Capacity Is Full!");
        }
        // kiem tra co check out truoc do chua
        if (parkingTicketRepository.existsByVehicleIdAndCheckOutTimeIsNull(vehicle.getId())) {
            throw new IllegalArgumentException("Vehicle is already checked in");
        }
        ParkingTicket parkingTicket = new ParkingTicket();
        parkingTicket.setVehicle(vehicle);
        parkingTicket.setZone(zone);
        parkingTicket.setCheckInTime(LocalDateTime.now());
        parkingTicket.setCheckOutTime(null);

        zone.setOccupiedSpots(zone.getOccupiedSpots() + 1);

        ParkingTicket savedTicket = parkingTicketRepository.save(parkingTicket);

        return new TicketResponse(
                savedTicket.getId(),
                savedTicket.getVehicle().getLicensePlate(),
                savedTicket.getZone().getName(),
                savedTicket.getCheckInTime(),
                savedTicket.getCheckOutTime()
        );
    }

    @Transactional
    @Override
    public TicketResponse checkOut(Long vehicleId) {
        ParkingTicket ticket = parkingTicketRepository
                .findByVehicleIdAndCheckOutTimeIsNull(vehicleId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Active parking ticket not found"
                        ));
        Zone zone = ticket.getZone();
        ticket.setCheckOutTime(LocalDateTime.now());
        if (zone.getOccupiedSpots() > 0) {
            zone.setOccupiedSpots(zone.getOccupiedSpots() - 1);
        }
        parkingTicketRepository.save(ticket);
        return new TicketResponse(
                ticket.getId(),
                ticket.getVehicle().getLicensePlate(),
                ticket.getZone().getName(),
                ticket.getCheckInTime(),
                ticket.getCheckOutTime()
        );
    }

    @Override
    public List<TicketSummaryResponse> summary() {
        LocalDate today = LocalDate.now();
        LocalDateTime start = today.atStartOfDay();
        LocalDateTime end = today.plusDays(1).atStartOfDay();
        return parkingTicketRepository.findParkingTicketsToday(start, end);
    }

    @Override
    public PageResponse<TicketResponse> getTicketHistory(int page, int size, String licensePlate, String fromDate, String toDate) {
        page = Math.max(0, page);
        size = Math.max(1, size);
        if(licensePlate == null || licensePlate.isBlank()) {
            licensePlate = "";
        }

        LocalDateTime from = null;
        LocalDateTime to = null;

        if (fromDate == null || fromDate.isBlank()) {
            from = LocalDateTime.of(1900, 1, 1, 0, 0);
        }

        if (toDate == null || toDate.isBlank()) {
            to = LocalDateTime.of(9999, 12, 31, 23, 59);
        }

        if (fromDate != null && !fromDate.isBlank()) {
            from = LocalDate.parse(fromDate).atStartOfDay();
        }

        if (toDate != null && !toDate.isBlank()) {
            to = LocalDate.parse(toDate).plusDays(1).atStartOfDay();
        }

        Pageable pageable = PageRequest.of(page, size);
        Page<TicketResponse> responsePage = parkingTicketRepository.getHistory(licensePlate, from, to, pageable);
        return new PageResponse<>(
                responsePage.getContent(),
                responsePage.getNumber(),
                responsePage.getSize(),
                responsePage.getTotalElements(),
                responsePage.getTotalPages(),
                responsePage.isLast()
        );
    }

    @Override
    public PageResponse<TicketResponse> getPagedTickets(int page, int size, String sortBy, String direction, String keyword) {
        page = Math.max(page, 0);
        size = Math.max(size, 1);
        Sort sort = Sort.unsorted();
        try
        {
            if(sortBy!= null && !sortBy.isBlank() && direction != null && !direction.isBlank()) {
                sort = Sort.by(Sort.Direction.fromString(direction), sortBy);
            }
        }
        catch (IllegalArgumentException e)
        {
            throw new IllegalArgumentException("Sort parameters are invalid!");
        }
        Pageable pageable = PageRequest.of(page, size, sort);
        keyword = (keyword == null) ? "" : keyword.trim();
        Page<TicketResponse> responsePage = parkingTicketRepository.findAllByKeyword(keyword, pageable);
        return new PageResponse<>(
                responsePage.getContent().stream().toList(),
                responsePage.getNumber(),
                responsePage.getSize(),
                responsePage.getTotalElements(),
                responsePage.getTotalPages(),
                responsePage.isLast()
        );
    }
}
