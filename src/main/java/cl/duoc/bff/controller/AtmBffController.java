package cl.duoc.bff.controller;

import cl.duoc.bff.model.Transaction;
import cl.duoc.bff.service.BankDataService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

/**
 * BFF ATM - limited endpoints focused on critical operations (balance & recent transactions)
 */
@RestController
public class AtmBffController {
    private final BankDataService svc;
    public AtmBffController(BankDataService svc){this.svc = svc;}

    @GetMapping("/atm/accounts/{accountNumber}/balance")
    public BigDecimal balance(@PathVariable String accountNumber){
        var a = svc.getAccountById(accountNumber);
        return a != null ? a.getBalance() : BigDecimal.ZERO;
    }

    @GetMapping("/atm/accounts/{accountNumber}/transactions")
    public List<Transaction> recent(@PathVariable String accountNumber){
        return svc.getTransactionsForAccount(accountNumber);
    }
}
