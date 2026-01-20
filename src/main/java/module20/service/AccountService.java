package module20.service;

import module20.model.Account;

public interface AccountService {

    void createAccount(Account account);
    boolean deleteAccount(Long id);
    Account getAccount(Long id);
}
