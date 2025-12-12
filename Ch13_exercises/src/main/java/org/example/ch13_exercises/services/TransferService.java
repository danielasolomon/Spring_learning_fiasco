package org.example.ch13_exercises.services;

import org.example.ch13_exercises.model.Account;
import org.example.ch13_exercises.repo.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class TransferService {
    private final AccountRepository accountRepository;

    public TransferService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }


    public void transferMoney(long idSender, long idReceiver, BigDecimal amount) {

        Account sender = accountRepository.findAccountById(idSender);
        Account receiver = accountRepository.findAccountById(idReceiver);

        BigDecimal senderNewAmount = sender.getAmount().subtract(amount);
        BigDecimal receiverNewAmount = receiver.getAmount().add(amount);

        accountRepository.changeAmount(idSender, receiverNewAmount);
        accountRepository.changeAmount(idReceiver, senderNewAmount);

        throw new RuntimeException("Oh no! Something went wrong!");
    }

    public List<Account> getAllAccounts(){
        return accountRepository.findAllAccounts();
    }
}
