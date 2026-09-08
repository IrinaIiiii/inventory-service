package ru.continent.inventoryservice.mapper;

import org.springframework.stereotype.Component;
import ru.continent.inventoryservice.model.dto.WarehouseDto;
import ru.continent.inventoryservice.model.entity.Warehouse;

import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class WarehouseMapper {

    public Warehouse toEntity(WarehouseDto warehouseDto){
        Warehouse warehouse = new Warehouse();
        warehouse.setId(warehouseDto.getId());
        warehouse.setCreatedAt(warehouseDto.getCreatedAt());
        warehouse.setName(warehouseDto.getName());
        warehouse.setLocation(warehouseDto.getLocation());
        return warehouse;
    }

    public WarehouseDto toDto(Warehouse warehouse){
        WarehouseDto warehouseDto = new WarehouseDto();
        warehouseDto.setId(warehouse.getId());
        warehouseDto.setCreatedAt(warehouse.getCreatedAt());
        warehouseDto.setName(warehouse.getName());
        warehouseDto.setLocation(warehouse.getLocation());
        return warehouseDto;
    }
}
