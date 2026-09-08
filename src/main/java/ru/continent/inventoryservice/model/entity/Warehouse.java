package ru.continent.inventoryservice.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "warehouses")
public class Warehouse {
//    id: UUID
//    name: String (not null)
//    location: String (not null)
//    createdAt: Instant

 @Id
 @GeneratedValue(strategy= GenerationType.UUID)
 private UUID id;

 @Column(name = "name", nullable=false)
 private String name;

 @Column(name = "location", nullable=false)
 private String location;

 @CreationTimestamp
 @Column(name = "created_at")
 private LocalDateTime createdAt;


}
