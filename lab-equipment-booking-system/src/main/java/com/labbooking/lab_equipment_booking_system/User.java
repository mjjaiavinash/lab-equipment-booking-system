package com.labbooking.lab_equipment_booking_system;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int userId;

    private String name;

    @Column(unique = true)
    private String email;

    private String role; // Student / Staff / Admin
    private String contactNo;
    private LocalDateTime joinDate = LocalDateTime.now();
}
