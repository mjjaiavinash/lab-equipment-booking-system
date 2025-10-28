package com.labbooking.lab_equipment_booking_system.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class BookingRequest {
    private int userId;
    private int equipmentId;
    private LocalDate bookingDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private int quantity;
}