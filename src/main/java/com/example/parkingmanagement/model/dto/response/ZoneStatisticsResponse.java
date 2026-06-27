package com.example.parkingmanagement.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ZoneStatisticsResponse {
    private Long id;
    private String name;
    private Long capacity;
    private Long occupiedSlots;
    private Long availableSlots;

    public ZoneStatisticsResponse(Long id, String name, Long capacity, Long occupiedSlots) {
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.occupiedSlots = occupiedSlots;
        this.availableSlots = this.capacity - this.occupiedSlots;
    }
}
