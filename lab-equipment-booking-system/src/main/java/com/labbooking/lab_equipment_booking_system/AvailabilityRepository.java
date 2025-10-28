package com.labbooking.lab_equipment_booking_system;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AvailabilityRepository extends JpaRepository<Availability, Integer> {
    List<Availability> findByEquipment_EquipmentIdAndDateAndStartTimeLessThanEqualAndEndTimeGreaterThanEqual(
            int equipmentId, LocalDate date, LocalTime startTime, LocalTime endTime);
}
