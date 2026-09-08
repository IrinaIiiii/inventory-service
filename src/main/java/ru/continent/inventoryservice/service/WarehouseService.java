package ru.continent.inventoryservice.service;


import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.continent.inventoryservice.mapper.WarehouseMapper;
import ru.continent.inventoryservice.model.dto.WarehouseDto;
import ru.continent.inventoryservice.model.entity.Warehouse;
import ru.continent.inventoryservice.repository.WarehouseRepository;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class WarehouseService {

//    POST /warehouses — создание склада
//    GET /warehouses — список складов
//    POST /inventory/add — добавление товара на склад (увеличение остатка)
//    POST /inventory/reserve — резервирование товара под заказ
//    POST /inventory/release — освобождение резерва
//    GET /inventory/{productId} — получение остатков по товару

    private final WarehouseMapper warehouseMapper;
    private final WarehouseRepository warehouseRepository;

    @Transactional
    public List<WarehouseDto> getWarehouses(){
        List<Warehouse> list = warehouseRepository.findAll();
        return list.stream().map(warehouse -> warehouseMapper.toDto(warehouse))
                .toList();
    }

    @Transactional
    public void saveWarehouse (WarehouseDto warehouseDto){
        Warehouse warehouse = warehouseMapper.toEntity(warehouseDto);
        warehouseRepository.save(warehouse);
    }

}
