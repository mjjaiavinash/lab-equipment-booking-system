package com.labbooking.lab_equipment_booking_system;

import com.labbooking.lab_equipment_booking_system.dto.BookingRequest; // ✅ Import DTO
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class MainController {

    @Autowired private UserRepository userRepo;
    @Autowired private EquipmentRepository equipmentRepo;
    @Autowired private BookingService bookingService; // ✅ Use Service
    @Autowired private AvailabilityRepository availabilityRepo;

    // ... (Other CRUD endpoints)

    // ✅ RECEIVES WEB SUBMISSION, DELEGATES SAVE TO SERVICE
    @PostMapping("/bookings")
    public ResponseEntity<?> createBooking(@RequestBody BookingRequest request) { // ✅ Uses DTO
        try {
            Booking newBooking = bookingService.createBooking(
                    request.getUserId(),
                    request.getEquipmentId(),
                    request.getBookingDate(),
                    request.getStartTime(),
                    request.getEndTime(),
                    request.getQuantity()
            );
            return new ResponseEntity<>(newBooking, HttpStatus.CREATED); // Returns success
        } catch (RuntimeException e) {
            Map<String, String> error = Map.of("error", e.getMessage());
            return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST); // Returns error message
        }
    }

    // ... (Other booking endpoints)

    // ✅ REPORTS: Fetches ALL bookings and filters for immediate visibility
    @GetMapping("/reports/equipmentusage")
    public List<Map<String, Object>> getEquipmentUsageReport() {
        List<Booking> bookings = bookingService.getAllBookings();

        return bookings.stream()
                // ✅ FIXED FILTER: Includes 'Pending' bookings
                .filter(b -> "Approved".equalsIgnoreCase(b.getStatus()) || "Pending".equalsIgnoreCase(b.getStatus()))
                .collect(Collectors.groupingBy(
                        b -> b.getEquipment().getName(),
                        Collectors.summingInt(Booking::getQuantity)
                ))
                .entrySet().stream()
                // ... (mapping logic) ...
                .map(entry -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("equipment", entry.getKey());
                    map.put("totalBookedUnits", entry.getValue());
                    return map;
                })
                .collect(Collectors.toList());
    }
}