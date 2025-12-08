package org.example.ch11_exercises.proxies;

import org.example.ch11_exercises.model.Payment;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;

@FeignClient(name = "payments", url = "${name.service.url}")
public interface PaymentsProxy {

    //@PostMapping("/payment")
    //Payment createPayment(@RequestHeader String requestId,
    //                      @RequestBody Payment payment);
}

