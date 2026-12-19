package com.payflow.payflow.services;

import com.payflow.payflow.model.Payment;
import com.payflow.payflow.model.PaymentNotFoundException;
import com.payflow.payflow.model.PaymentStatus;
import com.payflow.payflow.repository.PaymentRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentService {

    private static final String CURRENCY ="INR";

    private PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public Payment create(long amountINPaise){

        return paymentRepository.save(new Payment(amountINPaise, CURRENCY));
    }

    public List<Payment> listAll(){
        return  paymentRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"));
    }

    public Payment changeStatus(Long id, PaymentStatus newStatus){

        Payment payment = paymentRepository.findById(id).orElseThrow(()->new PaymentNotFoundException(id));
        payment.moveTo(newStatus);
        return paymentRepository.save(payment);

    }
}
