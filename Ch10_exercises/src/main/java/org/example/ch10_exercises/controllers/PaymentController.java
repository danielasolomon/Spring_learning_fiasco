package org.example.ch10_exercises.controllers;

import org.example.ch10_exercises.exceptions.NotEnoughMoneyException;
import org.example.ch10_exercises.model.ErrorDetails;
import org.example.ch10_exercises.model.PaymentDetails;
import org.example.ch10_exercises.services.PaymentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.logging.Logger;

@RestController
public class PaymentController {

    private static Logger logger = Logger.getLogger(PaymentController.class.getName());

    //private final PaymentService paymentService;
//
    //public PaymentController(PaymentService paymentService) {
    //    this.paymentService = paymentService;
    //}

    @PostMapping("/payment")
    public ResponseEntity<PaymentDetails> makePayment(@RequestBody PaymentDetails paymentDetails) {
        logger.info("Received payment" + paymentDetails.getAmount());
        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body(paymentDetails);
    }

    //@PostMapping("/payment")
    //public ResponseEntity<?> makePayment() {
    //    PaymentDetails paymentDetails = paymentService.processPayment();
    //    return ResponseEntity
    //            .status(HttpStatus.ACCEPTED)
    //            .body(paymentDetails);
    //}

    //@PostMapping("/payment")
    //public ResponseEntity<?> makePayment() {
    //    try{
    //        PaymentDetails paymentDetails = paymentService.processPayment();
    //        return ResponseEntity
    //                .status(HttpStatus.ACCEPTED)
    //                .body(paymentDetails);
    //    }catch(NotEnoughMoneyException e){
    //        ErrorDetails errorDetails = new ErrorDetails();
    //        errorDetails.setMessage("Not enough money");
    //        return ResponseEntity
    //                .badRequest()
    //                .body(errorDetails);
    //    }
    //}

}

