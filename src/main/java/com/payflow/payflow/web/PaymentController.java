package com.payflow.payflow.web;

import com.payflow.payflow.model.Payment;
import com.payflow.payflow.services.PaymentService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/payments")
public class PaymentController {
    private  PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public record CreatePaymentRequest(
            @NotNull(message = "amountInPaise is required")
            @Min(value = 100, message = "Minimum amount is ₹1 (100 paise)")
            long amountInPaise){}

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Payment createPayment(@Valid @RequestBody CreatePaymentRequest request){
        return  paymentService.create(request.amountInPaise());
    }

    @GetMapping
    public List<Payment> list(){
        return paymentService.listAll();
    }
}
