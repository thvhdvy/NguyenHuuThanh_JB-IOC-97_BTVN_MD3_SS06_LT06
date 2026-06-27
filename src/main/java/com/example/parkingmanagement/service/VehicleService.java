package com.example.parkingmanagement.service;

import com.example.parkingmanagement.model.dto.request.VehicleCreateRequest;
import com.example.parkingmanagement.model.dto.response.PageResponse;
import com.example.parkingmanagement.model.dto.response.VehicleResponse;
import jakarta.validation.Valid;

public interface VehicleService {
    PageResponse<VehicleResponse> getPagedVehicles(int page, int size, String sortBy, String direction, String keyword);

    VehicleResponse createVehicle(@Valid VehicleCreateRequest request);
}
