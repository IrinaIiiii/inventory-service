package ru.continent.inventoryservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.continent.inventoryservice.model.entity.InventoryItem;
import ru.continent.inventoryservice.model.entity.Warehouse;

import java.util.UUID;

@Repository
public interface InventoryItemRepository extends JpaRepository<InventoryItem, UUID>, JpaSpecificationExecutor<InventoryItem> {

    @Query("select t from InventoryItem t where t.productId = :idProduct")
    InventoryItem getInventoryItemIdProduct(@Param("idProduct") UUID idProduct);

}
