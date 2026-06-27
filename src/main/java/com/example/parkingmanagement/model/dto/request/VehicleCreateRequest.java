package com.example.parkingmanagement.model.dto.request;

import com.example.parkingmanagement.enums.VehicleType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VehicleCreateRequest {
    @NotBlank(message = "License plate is required")
    private String licensePlate;
    @NotBlank(message = "Color is required")
    private String color;
    @NotNull(message = "Vehicle type is required")
    private VehicleType type;
}
