package module20Hard.service;

import module20Hard.model.Account;
import module20Hard.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountService {


    @Autowired
    private AccountRepository accountRepository;

    public Account saveAccount(Account account) {
        return accountRepository.save(account);  // save() возвращает сохранённый объект с ID
    }


    public List<Account> findAccountsByFirstName(String firstName) {
        return accountRepository.findByFirstName(firstName);
    }

}
