package ru.continent.inventoryservice.model.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class WarehouseDto {

    private UUID id;
    private String name;
    private String location;
    private LocalDateTime createdAt;

}
