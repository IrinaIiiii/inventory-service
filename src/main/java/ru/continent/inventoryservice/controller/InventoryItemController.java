package ru.continent.inventoryservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import ru.continent.inventoryservice.mapper.InventoryItemMapper;
import ru.continent.inventoryservice.service.InventoryItemService;

import java.util.UUID;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/inventory")
public class InventoryItemController {

//    POST /warehouses — создание склада
//    GET /warehouses — список складов
//    POST /inventory/add — добавление товара на склад (увеличение остатка)
//    POST /inventory/reserve — резервирование товара под заказ
//    POST /inventory/release — освобождение резерва
//    GET /inventory/{productId} — получение остатков по товару

    private final InventoryItemMapper inventoryItemMapper;
    private final InventoryItemService inventoryItemService;

    @GetMapping("/{productId}")
    public Integer getQuantityProduct(@PathVariable UUID productId){
        return inventoryItemService.getQuantityProduct(productId);
    }

    @PostMapping("/add")
    public void addQuantity(@RequestParam UUID idProduct, @RequestParam  Integer quantity, @RequestParam UUID idWarehouse){
        inventoryItemService.addQuantity(idProduct, quantity, idWarehouse);
    }

    @PostMapping("/reserve")
    public void reservIn(@RequestParam UUID idProduct, @RequestParam Integer quantity) {
        inventoryItemService.reservIn(idProduct, quantity);
    }

    @PostMapping("/release")
    public void reservOut(@RequestParam UUID idProduct, @RequestParam Integer quantity){
        inventoryItemService.reservOut(idProduct,quantity);
    }

}
