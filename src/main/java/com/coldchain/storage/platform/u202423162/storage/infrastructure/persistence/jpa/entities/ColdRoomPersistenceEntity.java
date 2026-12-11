
package com.coldchain.storage.platform.u202423162.storage.infrastructure.persistence.jpa.entities;

import com.coldchain.storage.platform.u202423162.shared.domain.model.valueobjects.StorageCapacity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "cold_rooms")
@Getter
@Setter
@NoArgsConstructor
public class ColdRoomPersistenceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String roomCode;

    @Column(nullable = false)
    private String locationCode;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal availableCapacityAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StorageCapacity.Unit availableCapacityUnit;

    private Long activeBookingId;

    @Version
    private Long version;
}
