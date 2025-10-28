package com.labbooking.lab_equipment_booking_system;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Controller
public class BookingController {

    @Autowired
    private BookingRepository bookingRepo;

    @Autowired
    private EquipmentRepository equipmentRepo;

    @PostMapping("/bookings")
    public String saveBooking(
            @RequestParam("name") String name,
            @RequestParam("email") String email,
            @RequestParam("equipmentId") int equipmentId,
            @RequestParam("bookingDate") String bookingDate,
            @RequestParam("startTime") String startTime,
            @RequestParam("endTime") String endTime,
            @RequestParam("quantity") int quantity,
            Model model) {

        Equipment eq = equipmentRepo.findById(equipmentId)
                .orElseThrow(() -> new RuntimeException("Equipment not found"));

        Booking booking = new Booking();
        booking.setEquipment(eq);
        booking.setBookingDate(LocalDate.parse(bookingDate));
        booking.setStartTime(LocalTime.parse(startTime));
        booking.setEndTime(LocalTime.parse(endTime));
        booking.setQuantity(quantity);
        booking.setStatus("Pending");
        booking.setRequestedOn(LocalDate.now());

        bookingRepo.save(booking);

        model.addAttribute("message", "Booking submitted successfully!");
        return "booking_success"; // this is your success.html page
    }
}
