package com.labbooking.lab_equipment_booking_system;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Integer> {

    List<Booking> findByUserUserId(int userId);
    List<Booking> findByEquipmentEquipmentId(int equipmentId);

    // ✅ FIXED QUERY: Calculates the total quantity booked for a given time slot.
    @Query("SELECT SUM(b.quantity) FROM Booking b " +
            "WHERE b.equipment.equipmentId = :equipmentId " +
            "AND b.bookingDate = :date " +
            "AND b.status IN ('Pending', 'Approved') " +
            "AND (:requestedStartTime < b.endTime AND :requestedEndTime > b.startTime)")
    Integer sumBookedQuantityForSlot(
            @Param("equipmentId") int equipmentId,
            @Param("date") LocalDate date,
            @Param("requestedStartTime") LocalTime requestedStartTime,
            @Param("requestedEndTime") LocalTime requestedEndTime);
}
// Removed the flawed method: findByEquipmentEquipmentIdAndBookingDateAndStartTimeLessThanEqualAndEndTimeGreaterThanEqual