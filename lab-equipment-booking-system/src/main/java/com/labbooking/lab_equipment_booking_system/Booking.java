package com.labbooking.lab_equipment_booking_system;

import jakarta.persistence.*;
import lombok.Data; // ✅ Added Lombok Data import
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Data // ✅ Replaced manual getters/setters
@Table(name = "booking")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int bookingId;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "equipment_id")
    private Equipment equipment;

    private LocalDate bookingDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private int quantity; // ✅ Crucial field for tracking units
    private String status;
    private String approvedBy;
    private LocalDate requestedOn = LocalDate.now();
}
// Removed all manual getters/setters for cleaner code