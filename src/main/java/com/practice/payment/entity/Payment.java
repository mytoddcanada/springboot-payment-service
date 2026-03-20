package com.practice.payment.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.Data;

import java.time.LocalDateTime;

@Table
@Entity
@Data
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    @Min(value = 1, message = "Amount must be greater than 0")
    private double amount;

    private String status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}
