package account;

import org.springframework.stereotype.Component;
import user.User;

import java.util.HashMap;
import java.util.Map;

// сервис управления счетами: создание, пополнение, снятие, перевод, закрытие
@Component
public class AccountService {
    private final AccountProperties accountProperties;
    private final Map<Integer, Account> accounts;
    private Integer accountCount;

    public AccountService(AccountProperties accountProperties) {
        this.accountProperties = accountProperties;
        accounts = new HashMap<>();
        accountCount = 1;
//        this.accounts = accounts.stream()
//                .collect(Collectors.toMap(
//                        Account::getId,
//                        account -> account
//                ));
    }

    public Account createAccount(User user) {
        Account account = new Account(accountCount, user.getId(), accountProperties.getDefaultAmount());
        accounts.put(accountCount, account);
        user.addAccount(account);
        accountCount++;

        return account;
    }

    public Account getAccount(Integer accountId) {
        return accounts.get(accountId);
    }

    public Account deposit(Integer accountId, Integer amount) {
       Account account = getAccount(accountId);

       if (account == null) {
           throw new IllegalArgumentException("Account with id=" + accountId + " not found");
       }

       if (amount <= 0) {
           throw new IllegalArgumentException("Amount must be greater than zero");
       }

       Integer currentAmount = account.getMoneyAmount();

       if (amount > Integer.MAX_VALUE - currentAmount) {
           throw new IllegalArgumentException("Amount cannot be greater than the maximum allowed amount");
       }

       account.setMoneyAmount(currentAmount + amount);
       return account;
    }

}
