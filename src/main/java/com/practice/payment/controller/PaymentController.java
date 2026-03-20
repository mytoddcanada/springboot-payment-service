package com.practice.payment.controller;

import com.practice.payment.dto.PaymentDTO;
import com.practice.payment.entity.Payment;
import com.practice.payment.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/payments")
    public ResponseEntity<PaymentDTO> createPayment(@Valid @RequestBody PaymentDTO paymentdto){
        PaymentDTO response = paymentService.createPayment(paymentdto);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/payment/{id}/status")
    public  ResponseEntity<Map> updatePaymentStatus(@RequestBody PaymentDTO paymentdto,@PathVariable long id){
        String paymentStatus = paymentService.updatePaymentStatus(paymentdto, id);
        return ResponseEntity.ok(Map.of("status", paymentStatus));
    }

    @GetMapping("/payments/{id}")
    public ResponseEntity<PaymentDTO> getPaymentById(Long id){
        return ResponseEntity.ok(paymentService.getPaymentById(id));
    }

    @GetMapping("/payments")
    public ResponseEntity<List<PaymentDTO>> getAllPayments(){
        return ResponseEntity.ok(paymentService.getAllPayments());
    }

}
