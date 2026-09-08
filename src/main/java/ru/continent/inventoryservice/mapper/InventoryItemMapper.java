package ru.continent.inventoryservice.mapper;

import jakarta.persistence.Column;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;
import ru.continent.inventoryservice.model.dto.InventoryItemDto;
import ru.continent.inventoryservice.model.dto.WarehouseDto;
import ru.continent.inventoryservice.model.entity.InventoryItem;
import ru.continent.inventoryservice.model.entity.Warehouse;

import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class InventoryItemMapper {
//    private UUID id;
//    private UUID productId;
//    private UUID warehouseId;
//    private Integer availableQuantity;
//    private Integer reservedQuantity;
//    private LocalDateTime createdAt;
//    private LocalDateTime updatedAt;

    public InventoryItem toEntity(InventoryItemDto inventoryItemDto){
        InventoryItem inventoryItem = new InventoryItem();
        inventoryItem.setId(inventoryItemDto.getId());
        inventoryItem.setCreatedAt(inventoryItemDto.getCreatedAt());
        inventoryItem.setAvailableQuantity(inventoryItemDto.getAvailableQuantity());
        inventoryItem.setUpdatedAt(inventoryItemDto.getUpdatedAt());
        inventoryItem.setCreatedAt(inventoryItemDto.getCreatedAt());
        inventoryItem.setWarehouseId(inventoryItemDto.getWarehouseId());
        inventoryItem.setProductId(inventoryItemDto.getProductId());
        return inventoryItem;
    }

    public InventoryItemDto toDto(InventoryItem inventoryItem){
        InventoryItemDto inventoryItemDto  = new InventoryItemDto();
        inventoryItemDto.setId(inventoryItem.getId());
        inventoryItemDto.setCreatedAt(inventoryItem.getCreatedAt());
        inventoryItemDto.setAvailableQuantity(inventoryItem.getAvailableQuantity());
        inventoryItemDto.setUpdatedAt(inventoryItem.getUpdatedAt());
        inventoryItemDto.setCreatedAt(inventoryItem.getCreatedAt());
        inventoryItemDto.setWarehouseId(inventoryItem.getWarehouseId());
        inventoryItemDto.setProductId(inventoryItem.getProductId());
        return inventoryItemDto;
    }
}
