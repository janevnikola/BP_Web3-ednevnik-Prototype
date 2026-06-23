package com.nikola.web3ednevnikbackend.controller;

import com.nikola.web3ednevnikbackend.dto.payments.*;
import com.nikola.web3ednevnikbackend.service.payment.PlakjanjeService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.UUID;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    private final PlakjanjeService plakjanjeService;

    public PaymentController(PlakjanjeService plakjanjeService) {
        this.plakjanjeService = plakjanjeService;
    }

    //TODO:Se kreira payment
    @PostMapping("/create")
    public ResponseEntity<PlakjanjeCreatedResponseDTO> createPayment(@RequestBody @Valid CreatePaymentRequestDTO createPaymentRequestDTO) {


        PlakjanjeCreatedResponseDTO plakjanjeCreatedResponseDTO = this.plakjanjeService.createPayment(createPaymentRequestDTO);
        return new ResponseEntity<PlakjanjeCreatedResponseDTO>(plakjanjeCreatedResponseDTO, HttpStatus.CREATED);

    }

    //TODO: Roditel (client) prakja tx_hash
    @PostMapping("/{paymentId}/submit-tx")
    public ResponseEntity<Void> submitTransactionHash(@PathVariable UUID paymentId,
                                                      @RequestBody @Valid SubmitTXHashRequestDTO submitTXHashRequestDTO) {


        this.plakjanjeService.submitTransactionHash(paymentId, submitTXHashRequestDTO);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    //TODO:Validacija
    @PostMapping("/{paymentId}/validate")
    public ResponseEntity<Void> validatePayment(@PathVariable UUID paymentId) {


        this.plakjanjeService.validatePayment(paymentId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    //TODO:Kompletiranje na payment
    @PostMapping("/{paymentId}/complete")
    public ResponseEntity<Void> completePayment(@PathVariable UUID paymentId) {


        this.plakjanjeService.completePayment(paymentId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    //TODO: Get plakjanja za roditel
    @GetMapping("/parent/{roditelId}")
    public ResponseEntity<List<PlakjanjeResponseDTO>> getPaymentsByParent(@PathVariable UUID roditelId) {


        List<PlakjanjeResponseDTO> plakjanja_roditel = this.plakjanjeService.getByRoditel(roditelId);

        return new ResponseEntity<>(plakjanja_roditel, HttpStatus.OK);
    }

    //TODO: Get payments by soopstenie
    @GetMapping("/notice/{soopstenieId}")
    public ResponseEntity<List<PlakjanjeResponseDTO>> getPaymentsBySoopstenie(@PathVariable UUID soopstenieId) {
        List<PlakjanjeResponseDTO> plakjanjaBySoopstenie = this.plakjanjeService.getBySoopstenie(soopstenieId);

        return new ResponseEntity<>(plakjanjaBySoopstenie, HttpStatus.OK);
    }
}