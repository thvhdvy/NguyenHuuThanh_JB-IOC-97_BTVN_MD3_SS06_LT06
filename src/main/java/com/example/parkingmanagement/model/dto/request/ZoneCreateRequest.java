package com.example.parkingmanagement.model.dto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ZoneCreateRequest {
    @NotBlank
    private String name;

    @Positive
    private Long capacity;
}
