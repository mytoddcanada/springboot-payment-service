package com.practice.payment.service;

import com.practice.payment.dto.PaymentDTO;
import com.practice.payment.entity.Payment;
import com.practice.payment.exception.InvalidPaymentException;
import com.practice.payment.exception.PaymentNotFoundException;
import com.practice.payment.repository.PaymentRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public PaymentDTO createPayment(PaymentDTO paymentdto) {

        if(paymentdto.getAmount() <= 0){
            throw new InvalidPaymentException("Amount must be greater than 0");
        }

        Payment payment = new Payment();
        payment.setUserId(paymentdto.getUserId());
        payment.setAmount(paymentdto.getAmount());
        payment.setStatus("PENDING");
        payment.setCreatedAt(LocalDateTime.now());

        log.info("Creating payment for userId: {}, amount: {}", paymentdto.getUserId(), paymentdto.getAmount());

        return mapToResponse(paymentRepository.save(payment));
    }

    public String updatePaymentStatus(PaymentDTO paymentdto, Long id) {

        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new PaymentNotFoundException("Payment not found"));

        payment.setStatus("SUCCESS");
        payment.setUpdatedAt(LocalDateTime.now());

        Payment savedPayment = paymentRepository.save(payment);

        log.info("Payment id: {} updated to status: {}", id, savedPayment.getStatus());

        return savedPayment.getStatus();
    }

    public PaymentDTO getPaymentById(Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new PaymentNotFoundException("Payment not found with id: " + id));

        return mapToResponse(payment);
    }


    public List<PaymentDTO> getAllPayments() {
        List<Payment> payments = paymentRepository.findAll();
        return payments.stream().map(this::mapToResponse).toList();
    }


    private PaymentDTO mapToResponse(Payment payment) {
        PaymentDTO paymentdto = new PaymentDTO();
        paymentdto.setId(payment.getId());
        paymentdto.setUserId(payment.getUserId());
        paymentdto.setAmount(payment.getAmount());
        paymentdto.setStatus(payment.getStatus());
        paymentdto.setCreatedAt(payment.getCreatedAt());
        return paymentdto;
    }

}
