package fr.miage.estia.accountservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

// C'est pas bien il faut un service et des DTO toussa
@RestController
@RequestMapping("/accounts")
public class AccountController {
    //#pasbien
    private final AccountRepository accountRepository;
    private final CustomerClient customerClient;

    @Autowired
    public AccountController(AccountRepository accountRepository, CustomerClient customerClient) {
        this.accountRepository = accountRepository;
        this.customerClient = customerClient;
    }

    @GetMapping
    public List<Account> getAllAccounts()
    {
        List<Account> accountList = accountRepository.findAll();
        accountList.forEach(account -> {
            account.setCustomer(customerClient.getCustomerById(account.getCustomerId()));
        });
        return accountList;
    }

    @GetMapping("/{id}")
    public Account getAccountById(@PathVariable String id)
    {
        Optional<Account> accountOptional = accountRepository.findById(id);
        if (accountOptional.isPresent())
        {
            Account account = accountOptional.get();
            account.setCustomer(customerClient.getCustomerById(account.getCustomerId()));
            return account;
        }
        return null;
    }
}
