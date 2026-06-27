package com.example.parkingmanagement.controller;

import com.example.parkingmanagement.model.dto.request.TicketCreateRequest;
import com.example.parkingmanagement.model.dto.response.ApiResponse;
import com.example.parkingmanagement.model.dto.response.PageResponse;
import com.example.parkingmanagement.model.dto.response.TicketResponse;
import com.example.parkingmanagement.model.dto.response.TicketSummaryResponse;
import com.example.parkingmanagement.model.entity.ParkingTicket;
import com.example.parkingmanagement.repository.ParkingTicketRepository;
import com.example.parkingmanagement.service.ParkingService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tickets")
public class ParkingTicketController {

    private final ParkingService parkingService;

    public ParkingTicketController(ParkingService parkingService) {
        this.parkingService = parkingService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<TicketResponse>>> getAllTickets(
            @RequestParam (defaultValue = "0") int page,
            @RequestParam (defaultValue = "10") int size,
            @RequestParam (required = false) String sortBy,
            @RequestParam (required = false) String direction,
            @RequestParam (required = false) String keyword
    ) {
        return ResponseEntity.ok(new ApiResponse<>(true, "Ticket found", parkingService.getPagedTickets(page, size, sortBy, direction, keyword)));
    }

    @PostMapping("/check-in")
    public ResponseEntity<ApiResponse<TicketResponse>> checkIn(@Valid @RequestBody TicketCreateRequest request) {
        return ResponseEntity.ok(new ApiResponse<>(true, "Checked In Successfully", parkingService.checkIn(request)));
    }

    @PutMapping("/check-out/{vehicleId}")
    public ResponseEntity<ApiResponse<TicketResponse>> checkOut(@PathVariable Long vehicleId) {
        return ResponseEntity.ok(new ApiResponse<>(true, "Checked Out Successfully", parkingService.checkOut(vehicleId)));
    }

    @GetMapping("/summary")
    public ResponseEntity<ApiResponse<List<TicketSummaryResponse>>> summary() {
        return ResponseEntity.ok(new ApiResponse<>(true, "Today Summary", parkingService.summary()));
    }

    @GetMapping("/history")
    public ResponseEntity<ApiResponse<PageResponse<TicketResponse>>> getTicketHistory(
            @RequestParam (defaultValue = "0") int page,
            @RequestParam (defaultValue = "10") int size,
            @RequestParam (required = false) String licensePlate,
            @RequestParam (required = false) String fromDate,
            @RequestParam (required = false) String toDate
    )
    {
        return ResponseEntity.ok(new ApiResponse<>(true, "Ticket History", parkingService.getTicketHistory(page, size, licensePlate, fromDate, toDate)));
    }
}
