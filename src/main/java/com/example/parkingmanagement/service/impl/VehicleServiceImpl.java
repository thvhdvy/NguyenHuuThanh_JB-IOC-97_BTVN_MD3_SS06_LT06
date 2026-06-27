package com.example.parkingmanagement.service.impl;

import com.example.parkingmanagement.model.dto.request.VehicleCreateRequest;
import com.example.parkingmanagement.model.dto.response.PageResponse;
import com.example.parkingmanagement.model.dto.response.VehicleResponse;
import com.example.parkingmanagement.model.entity.Vehicle;
import com.example.parkingmanagement.repository.VehicleRepository;
import com.example.parkingmanagement.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class VehicleServiceImpl implements VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;


    @Override
    public PageResponse<VehicleResponse> getPagedVehicles(int page, int size, String sortBy, String direction, String keyword) {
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
        Page<VehicleResponse> vehiclePage = vehicleRepository.findAllByKeyword(keyword, pageable);
        return new PageResponse<>(
                vehiclePage.getContent().stream().toList(),
                vehiclePage.getNumber(),
                vehiclePage.getSize(),
                vehiclePage.getTotalElements(),
                vehiclePage.getTotalPages(),
                vehiclePage.isLast()
        );
    }

    @Override
    public VehicleResponse createVehicle(VehicleCreateRequest request) {
        if(vehicleRepository.existsByLicensePlate(request.getLicensePlate()))
        {
            throw new IllegalArgumentException("LicensePlate already exists!");
        }

        Vehicle vehicle = new Vehicle();
        vehicle.setLicensePlate(request.getLicensePlate());
        vehicle.setColor(request.getColor());
        vehicle.setType(request.getType());

        vehicleRepository.save(vehicle);

        return new VehicleResponse(vehicle.getId(), vehicle.getLicensePlate(), vehicle.getColor(), vehicle.getType());
    }
}
