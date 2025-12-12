package org.example.ch14_exercises.repo;

import org.example.ch14_exercises.model.Account;
import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface AccountRepository extends CrudRepository<Account,Long> {

    //List<Account> findAccountByName(String name);

    @Query("SELECT * FROM account WHERE name = :name")
    List<Account> findAccountByNameAndName(String name);

    @Modifying
    @Query("UPDATE account SET amount = :amount WHERE id = :id")
    void changeAmount(long id, BigDecimal amount);
}
