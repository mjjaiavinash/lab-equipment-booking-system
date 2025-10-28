package com.labbooking.lab_equipment_booking_system;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "equipment")
public class Equipment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int equipmentId;

    private String name;
    private String description;
    private int quantity;
    private String location;
    private LocalDateTime addedOn = LocalDateTime.now();
}
