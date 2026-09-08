package ru.continent.inventoryservice.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import ru.continent.inventoryservice.model.enums.TypeStockMovement;

import java.time.LocalDateTime;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "stock_movement")
public class StockMovement {


//    id: UUID
//    productId: UUID (not null)
//    warehouseId: UUID (not null) (foreign key on warehouese)
//    type: IN | OUT | RESERVE | RELEASE
//    quantity: Integer (> 0)
//    createdAt: Instant

    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    private UUID id;

    @Column(name="productId")
    private UUID productId;


    @ManyToOne
    @JoinColumn(name =  "warehouseId")
    private Warehouse warehouse;

    @Column(name="quantity")
    private Integer quantity;

    @CreationTimestamp
    @Column(name="createdAt")
    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    @Column(name="typeStockMovement")
    private TypeStockMovement typeStockMovement;
}
