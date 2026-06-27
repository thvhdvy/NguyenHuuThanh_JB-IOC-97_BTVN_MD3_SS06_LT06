package com.example.parkingmanagement.service;

import com.example.parkingmanagement.model.dto.request.TicketCreateRequest;
import com.example.parkingmanagement.model.dto.response.PageResponse;
import com.example.parkingmanagement.model.dto.response.TicketResponse;
import com.example.parkingmanagement.model.dto.response.TicketSummaryResponse;

import java.util.List;

public interface ParkingService {
    TicketResponse checkIn(TicketCreateRequest request);

    TicketResponse checkOut(Long vehicleId);

    List<TicketSummaryResponse> summary();

    PageResponse<TicketResponse> getTicketHistory(int page, int size, String licensePlate, String fromDate, String toDate);

    PageResponse<TicketResponse> getPagedTickets(int page, int size, String sortBy, String direction, String keyword);
}
