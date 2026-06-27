package com.example.parkingmanagement.controller;

import com.example.parkingmanagement.model.dto.request.VehicleCreateRequest;
import com.example.parkingmanagement.model.dto.response.ApiResponse;
import com.example.parkingmanagement.model.dto.response.PageResponse;
import com.example.parkingmanagement.model.dto.response.VehicleResponse;
import com.example.parkingmanagement.model.entity.Vehicle;
import com.example.parkingmanagement.service.VehicleService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<VehicleResponse>>> getAllVehicles(
            @RequestParam (defaultValue = "0") int page,
            @RequestParam (defaultValue = "10") int size,
            @RequestParam (required = false) String sortBy,
            @RequestParam (required = false) String direction,
            @RequestParam (required = false) String keyword
    ) {
        return ResponseEntity.ok(new ApiResponse<>(true, "Vehicle found", vehicleService.getPagedVehicles(page, size, sortBy, direction, keyword)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<VehicleResponse>> createVehicle(@Valid @RequestBody VehicleCreateRequest request)
    {
        return ResponseEntity.ok(new ApiResponse<>(true, "Vehicle created", vehicleService.createVehicle(request)));
    }

}
