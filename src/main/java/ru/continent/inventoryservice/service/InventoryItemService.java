package ru.continent.inventoryservice.service;


import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.continent.inventoryservice.exception.NotAvailableQuantityProductException;
import ru.continent.inventoryservice.mapper.InventoryItemMapper;
import ru.continent.inventoryservice.model.entity.InventoryItem;
import ru.continent.inventoryservice.repository.InventoryItemRepository;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class InventoryItemService {

 private final InventoryItemMapper inventoryItemMapper;
 private final InventoryItemRepository inventoryItemRepository;

    //    POST /warehouses — создание склада
//    GET /warehouses — список складов
//    POST /inventory/add — добавление товара на склад (увеличение остатка)
//    POST /inventory/reserve — резервирование товара под заказ
//    POST /inventory/release — освобождение резерва
//    GET /inventory/{productId} — получение остатков по товару

 @Transactional
 public Integer getQuantityProduct(UUID idProduct){
  return inventoryItemRepository.getInventoryItemIdProduct(idProduct).getAvailableQuantity();
 }

 @Transactional
public void addQuantity(UUID idProduct, Integer quantity, UUID idWwarehouse){
 if (inventoryItemRepository.getInventoryItemIdProduct(idProduct) == null) {
  InventoryItem inventoryItem = new InventoryItem();
  inventoryItem.setWarehouseId(idWwarehouse);
  inventoryItem.setProductId(idProduct);
  inventoryItem.setAvailableQuantity(quantity);
  inventoryItem.setReservedQuantity(0);
  inventoryItemRepository.save(inventoryItem);
 }
 else {
  Integer beforQuantity = inventoryItemRepository.getInventoryItemIdProduct(idProduct).getAvailableQuantity();
  Integer afteQuantity = beforQuantity + quantity;
  inventoryItemRepository.getInventoryItemIdProduct(idProduct).setAvailableQuantity(afteQuantity);
 }
}

@Transactional
 public void reservIn(UUID idProduct, Integer quantity){
  InventoryItem inventoryItem = inventoryItemRepository.getInventoryItemIdProduct(idProduct);
  if(inventoryItem.getAvailableQuantity()>=quantity) {
   inventoryItem.setAvailableQuantity(inventoryItem.getAvailableQuantity() - quantity);
   inventoryItem.setReservedQuantity(inventoryItem.getReservedQuantity() + quantity);
  } else {
   throw new NotAvailableQuantityProductException("нет столько сколько хочешь зарезервировать");
  }
 }

 @Transactional
 public void reservOut(UUID idProduct, Integer quantity) {
  InventoryItem inventoryItem = inventoryItemRepository.getInventoryItemIdProduct(idProduct);
  inventoryItem.setAvailableQuantity(inventoryItem.getAvailableQuantity() + quantity);
  inventoryItem.setReservedQuantity(inventoryItem.getReservedQuantity() - quantity);
 }
}
