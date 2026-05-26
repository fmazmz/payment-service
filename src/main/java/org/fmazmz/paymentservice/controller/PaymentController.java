package org.fmazmz.paymentservice.controller;

import lombok.RequiredArgsConstructor;
import org.fmazmz.paymentservice.dto.BalanceTransferRequest;
import org.fmazmz.paymentservice.model.Transaction;
import org.fmazmz.paymentservice.service.PaymentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<Transaction> transfer(@RequestBody BalanceTransferRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(paymentService.transfer(request));
    }
}
