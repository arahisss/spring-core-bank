package account;

import org.springframework.stereotype.Component;
import user.User;

import java.util.HashMap;
import java.util.Map;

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

}
