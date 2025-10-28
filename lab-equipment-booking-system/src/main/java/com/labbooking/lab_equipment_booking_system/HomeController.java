package com.labbooking.lab_equipment_booking_system;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping("/")
    public String home() { return "index"; }

    @GetMapping("/booking")
    public String booking() { return "booking"; }

    @GetMapping("/reports")
    public String reports() { return "reports"; }
}
