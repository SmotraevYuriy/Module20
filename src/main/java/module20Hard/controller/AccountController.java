package module20Hard.controller;

import module20Hard.model.Account;
import module20Hard.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/account")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @PostMapping
    public ResponseEntity<Account> saveAccount(@RequestBody Account account) {
        Account savedAccount = accountService.saveAccount(account);
        return new ResponseEntity<>(savedAccount, HttpStatus.CREATED);
    }


    @GetMapping("/search/by-first-name")
    public ResponseEntity<List<Account>> findAccountsByFirstName(@RequestParam String firstName) {
        List<Account> accounts = accountService.findAccountsByFirstName(firstName);
        return new ResponseEntity<>(accounts, HttpStatus.OK);
    }

}
