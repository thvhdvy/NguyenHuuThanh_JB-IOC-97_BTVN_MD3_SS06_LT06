package com.example.parkingmanagement.repository;


import com.example.parkingmanagement.model.dto.response.VehicleResponse;
import com.example.parkingmanagement.model.entity.Vehicle;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    @Query("""
            SELECT new com.example.parkingmanagement.model.dto.response.VehicleResponse(v.id, v.licensePlate, v.color, v.type) 
            FROM Vehicle v 
            WHERE LOWER(v.licensePlate) LIKE LOWER(CONCAT('%', :keyword, '%')) 
            """)
    Page<VehicleResponse> findAllByKeyword(@Param("keyword") String keyword, Pageable pageable);

    boolean existsByLicensePlate(@NotBlank(message = "License plate is required") String licensePlate);
}
