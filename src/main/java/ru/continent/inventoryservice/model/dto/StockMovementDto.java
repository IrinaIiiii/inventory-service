package ru.continent.inventoryservice.model.dto;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import ru.continent.inventoryservice.model.enums.TypeStockMovement;

import java.time.LocalDateTime;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class StockMovementDto {

    private UUID id;
    private UUID productId;
    private UUID warehouseId;
    private Integer quantity;
    private LocalDateTime createdAt;
    private TypeStockMovement typeStockMovement;
}
