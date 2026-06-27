package com.example.parkingmanagement.service;

import com.example.parkingmanagement.model.dto.request.ZoneCreateRequest;
import com.example.parkingmanagement.model.dto.response.PageResponse;
import com.example.parkingmanagement.model.dto.response.ZoneResponse;
import com.example.parkingmanagement.model.dto.response.ZoneStatisticsResponse;
import jakarta.validation.Valid;

import java.util.List;

public interface ZoneService {
    ZoneResponse createZone(@Valid ZoneCreateRequest request);

    PageResponse<ZoneResponse> getPagedVehicles(int page, int size, String sortBy, String direction, String keyword);

    List<ZoneStatisticsResponse> getZoneStatsV1();

    List<ZoneStatisticsResponse> getZoneStatsV2();
}
