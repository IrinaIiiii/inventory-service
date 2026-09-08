package ru.continent.inventoryservice.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "inventory_item")
public class InventoryItem {

//    id: UUID
//    productId: UUID (not null)
//    warehouseId: UUID (not null) (foreign key on warehouese)
//    availableQuantity: Integer (>= 0)
//    reservedQuantity: Integer (>= 0)
//    updatedAt: Instant

    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    private UUID id;

    @Column(name="product_id", unique=true)
    private UUID productId;

    @Column(name="warehouse_id")
    private UUID warehouseId;

    @Column(name="available_quantity")
    private Integer availableQuantity;

    @Column(name="reserved_quantity")
    private Integer reservedQuantity;

    @CreationTimestamp
    @Column(name="created_at")
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name="updated_at")
    private LocalDateTime updatedAt;
}
