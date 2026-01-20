package module20.service;

import module20.model.Account;
import module20.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Override
    public void createAccount(Account account) {
        accountRepository.save(account);
    }

    @Override
    public boolean deleteAccount(Long id) {
        return accountRepository.delete(id);
    }

    @Override
    public Account getAccount(Long id) {
        return accountRepository.get(id);
    }
}
