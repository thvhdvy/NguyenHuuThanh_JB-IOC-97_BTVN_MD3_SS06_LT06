package com.example.parkingmanagement.service.impl;

import com.example.parkingmanagement.exception.DuplicateResourceException;
import com.example.parkingmanagement.model.dto.request.ZoneCreateRequest;
import com.example.parkingmanagement.model.dto.response.PageResponse;
import com.example.parkingmanagement.model.dto.response.VehicleResponse;
import com.example.parkingmanagement.model.dto.response.ZoneResponse;
import com.example.parkingmanagement.model.dto.response.ZoneStatisticsResponse;
import com.example.parkingmanagement.model.entity.Zone;
import com.example.parkingmanagement.repository.ZoneRepository;
import com.example.parkingmanagement.service.ZoneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ZoneServiceImpl implements ZoneService {

    @Autowired
    private ZoneRepository zoneRepository;

    @Override
    public ZoneResponse createZone(ZoneCreateRequest request) {
        if(zoneRepository.existsByName(request.getName()))
        {
            throw new DuplicateResourceException("Zone already exists");
        }
        Zone zone = Zone.builder()
                .name(request.getName())
                .capacity(request.getCapacity())
                .occupiedSpots(0L)
                .build();
        Zone savedZone = zoneRepository.save(zone);
        return new ZoneResponse(savedZone.getId(), savedZone.getName(), savedZone.getCapacity(), savedZone.getOccupiedSpots());
    }

    @Override
    public PageResponse<ZoneResponse> getPagedVehicles(int page, int size, String sortBy, String direction, String keyword) {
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
        Page<ZoneResponse> zonePage = zoneRepository.findAllByKeyword(keyword, pageable);
        return new PageResponse<>(
                zonePage.getContent().stream().toList(),
                zonePage.getNumber(),
                zonePage.getSize(),
                zonePage.getTotalElements(),
                zonePage.getTotalPages(),
                zonePage.isLast()
        );
    }

    @Override
    public List<ZoneStatisticsResponse> getZoneStatsV1() {
        return zoneRepository.findAll().stream().map(
                zone -> new ZoneStatisticsResponse(
                        zone.getId(),
                        zone.getName(),
                        zone.getCapacity(),
                        zone.getOccupiedSpots()
                )
        ).toList();
    }

    @Override
    public List<ZoneStatisticsResponse> getZoneStatsV2() {
        return zoneRepository.getZoneStatsV2();
    }
}
