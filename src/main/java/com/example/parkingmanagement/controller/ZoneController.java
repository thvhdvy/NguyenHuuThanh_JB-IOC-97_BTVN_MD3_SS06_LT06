package com.example.parkingmanagement.controller;


import com.example.parkingmanagement.model.dto.request.ZoneCreateRequest;
import com.example.parkingmanagement.model.dto.response.*;
import com.example.parkingmanagement.model.entity.Zone;
import com.example.parkingmanagement.service.ZoneService;
import jakarta.validation.Valid;
import lombok.Getter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
//@RequestMapping("/api/v1/zones")
public class ZoneController {
    private final ZoneService zoneService;
    public ZoneController(ZoneService zoneService) {
        this.zoneService = zoneService;
    }

    @GetMapping("/api/v1/zones")
    public ResponseEntity<ApiResponse<PageResponse<ZoneResponse>>> getPagedZone(
            @RequestParam (defaultValue = "0") int page,
            @RequestParam (defaultValue = "10") int size,
            @RequestParam (required = false) String sortBy,
            @RequestParam (required = false) String direction,
            @RequestParam (required = false) String keyword
    ){
        return ResponseEntity.ok(new ApiResponse<>(true, "Zone found", zoneService.getPagedVehicles(page, size, sortBy, direction, keyword)));
    }

    @PostMapping("/api/v1/zones")
    public ResponseEntity<ApiResponse<ZoneResponse>> createZone(@Valid @RequestBody ZoneCreateRequest request){
        return ResponseEntity.ok(new ApiResponse<>(true, "Zone created", zoneService.createZone(request)));
    }

    @GetMapping("/api/v1/zones/stats")
    public ResponseEntity<ApiResponse<List<ZoneStatisticsResponse>>> getZoneStatsV1()
    {
        return ResponseEntity.ok(new ApiResponse<>(true, "Zone Stats V1", zoneService.getZoneStatsV1()));
    }

    @GetMapping("/api/v2/zones/stats")
    public ResponseEntity<ApiResponse<List<ZoneStatisticsResponse>>> getZoneStatsV2()
    {
        return ResponseEntity.ok(new ApiResponse<>(true, "Zone Stats V2", zoneService.getZoneStatsV2()));
    }


}
