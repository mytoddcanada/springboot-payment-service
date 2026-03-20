package com.practice.payment.dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PaymentDTO {

    private Long id;

    private Long userId;

    private double amount;

    private String status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
