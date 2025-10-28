package com.labbooking.lab_equipment_booking_system;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class BookingService {

    @Autowired private BookingRepository bookingRepo;
    @Autowired private EquipmentRepository equipmentRepo;
    @Autowired private UserRepository userRepo;
    @Autowired private AvailabilityRepository availabilityRepo;

    // ✅ MODIFIED SIGNATURE: Includes 'quantity' and removes 'status' (set inside)
    public Booking createBooking(int userId, int equipmentId,
                                 LocalDate bookingDate, LocalTime startTime,
                                 LocalTime endTime, int quantity) {

        // 1. Validate IDs
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));

        Equipment equipment = equipmentRepo.findById(equipmentId)
                .orElseThrow(() -> new RuntimeException("Equipment not found with ID: " + equipmentId));

        // 2. Quantity and Overlap Checks (BUSINESS LOGIC)
        if (quantity <= 0) {
            throw new RuntimeException("Quantity must be greater than zero.");
        }

        Integer totalBookedQuantity = bookingRepo.sumBookedQuantityForSlot(
                equipmentId, bookingDate, startTime, endTime);

        int currentBooked = totalBookedQuantity != null ? totalBookedQuantity : 0;
        int availableToBook = equipment.getQuantity() - currentBooked;

        if (quantity > availableToBook) {
            throw new RuntimeException("Only " + availableToBook + " units are available for booking during this time slot.");
        }

        // 3. Create and SAVE Booking to MySQL
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setEquipment(equipment);
        booking.setBookingDate(bookingDate);
        booking.setStartTime(startTime);
        booking.setEndTime(endTime);
        booking.setQuantity(quantity);
        booking.setStatus("Pending"); // Default status
        booking.setRequestedOn(LocalDate.now());

        return bookingRepo.save(booking); // ✅ THIS SAVES THE RECORD TO MYSQL
    }

    // ... (rest of service methods)
    public List<Booking> getAllBookings() {
        return bookingRepo.findAll();
    }
    // ...
}