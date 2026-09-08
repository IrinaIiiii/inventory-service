package ru.continent.inventoryservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import ru.continent.inventoryservice.model.dto.WarehouseDto;
import ru.continent.inventoryservice.service.WarehouseService;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/warehouses")
public class WarehouseController {

    //    POST /warehouses — создание склада
//    GET /warehouses — список складов
//    POST /inventory/add — добавление товара на склад (увеличение остатка)
//    POST /inventory/reserve — резервирование товара под заказ
//    POST /inventory/release — освобождение резерва
//    GET /inventory/{productId} — получение остатков по товару

    private final WarehouseService warehouseService;

    @GetMapping
    public List<WarehouseDto> getWarehouses(){
        return warehouseService.getWarehouses();
    }

    @PostMapping("/add")
    public void saveWarehouse (@RequestBody @Valid WarehouseDto warehouseDto){
        warehouseService.saveWarehouse(warehouseDto);
    }
}
