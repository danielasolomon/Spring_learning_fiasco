package org.example.ch10_exercises.services;

import org.example.ch10_exercises.exceptions.NotEnoughMoneyException;
import org.example.ch10_exercises.model.PaymentDetails;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    public PaymentDetails processPayment() {
        throw new NotEnoughMoneyException();
    }
}