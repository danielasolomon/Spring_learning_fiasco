package org.example.ch14_exercises.controllers;


import org.example.ch14_exercises.model.Account;
import org.example.ch14_exercises.services.TransferService;
import org.example.ch14_exercises.web.dto.TransferRequest;
import org.springframework.web.bind.annotation.*;

@RestController
public class AccountController {

    private final TransferService transferService;

    public AccountController(TransferService transferService) {
        this.transferService = transferService;
    }

    @PostMapping("/transfer")
    public void transferMoney(@RequestBody TransferRequest request) {
        transferService.transferMoney(
                request.getSenderAccountId(),
                request.getReceiverAccountId(),
                request.getAmount()
        );
    }

    @GetMapping("/accounts")
    public Iterable<Account> getAllAccounts(@RequestParam(required = false) String name) {
        if(name == null){
            return transferService.getAllAccounts();
        }else{
            return transferService.findAccountByName(name);
        }
    }
}
