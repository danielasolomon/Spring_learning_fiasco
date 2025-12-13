package org.example.ch11_exercises.controllers;

import org.example.ch11_exercises.model.Payment;
//import org.example.ch11_exercises.proxies.PaymentsProxy;
import org.example.ch11_exercises.proxies.PaymentsProxy;
import org.example.ch11_exercises.proxies.RestPaymentsProxy;
import org.example.ch11_exercises.proxies.WebClientPaymentsProxy;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.logging.Logger;

@RestController
public class PaymentsController {

    ///////////////// Controller for third example using WebClient ////////////////////

    private final WebClientPaymentsProxy paymentsProxy;

    public PaymentsController(WebClientPaymentsProxy paymentsProxy) {
        this.paymentsProxy = paymentsProxy;
    }

    @PostMapping("/payment")
    public Mono<Payment> createPayment(@RequestBody Payment payment) {
        String requestId = UUID.randomUUID().toString();
        return paymentsProxy.createPayment(requestId, payment);
    }


    ///////////////// Controller for second example using RestTemplate ////////////////


    //private final RestPaymentsProxy paymentsProxy;
//
    //public PaymentsController(RestPaymentsProxy paymentsProxy) {
    //    this.paymentsProxy = paymentsProxy;
    //}
//
    //@PostMapping("/payment")
    //public Payment createPayment(@RequestBody Payment payment) {
    //    return paymentsProxy.createPayment(payment);
    //}


    ///////////////// Controller for first example using OpenFeign ////////////////


    //private final PaymentsProxy paymentsProxy;
//
    //public PaymentsController(PaymentsProxy paymentsProxy) {
    //    this.paymentsProxy = paymentsProxy;
    //}
//
    //@PostMapping("/payment")
    //public Payment createPayment(@RequestBody Payment payment) {
    //    String requestId = UUID.randomUUID().toString();
    //    return paymentsProxy.createPayment(requestId, payment);
    //}



    //////////////////////////////////////////////////////////////////////



    //private static Logger logger = Logger.getLogger(PaymentsController.class.getName());
//
    //@PostMapping("/payment")
    //public ResponseEntity<Payment> createPayment(@RequestHeader String requstId,
    //                                             @RequestBody Payment payment
    //) {
    //    logger.info("Received request with ID: " + requstId + " ; Payment Amount" + payment.getAmount());
//
    //    payment.setId(UUID.randomUUID().toString());
//
    //    return ResponseEntity
    //            .status(HttpStatus.OK)
    //            .header("requestId", requstId)
    //            .body(payment);
    //}
}
