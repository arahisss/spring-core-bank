package account;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class AccountService {

    private final Map<Integer, Account> accounts;

    public AccountService(List<Account> accounts) {
        this.accounts = accounts.stream()
                .collect(Collectors.toMap(
                        Account::getId,
                        account -> account
                ));
    }

}
