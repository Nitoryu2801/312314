package com.coldchain.storage.platform.u202423162.storage.infrastructure.persistence.jpa.entities;
import com.coldchain.storage.platform.u202423162.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202423162.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.coldchain.storage.platform.u202423162.storage.domain.model.valueobjects.BookingStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "storage_bookings")
@Getter
@Setter
@NoArgsConstructor
public class StorageBookingPersistenceEntity extends AuditableAbstractPersistenceEntity {
    @Column(nullable = false)
    private Long roomId;

    @Column(nullable = false)
    private String customerCode;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal requestedCapacityAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StorageCapacity.Unit requestedCapacityUnit;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus bookingStatus;

    @Column(nullable = false)
    private LocalDateTime requestedAt;
}
