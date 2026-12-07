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
    }

    public Account createAccount(User user) {
        Account account = new Account(accountCount, user.getId(), accountProperties.getDefaultAmount());
        accounts.put(accountCount, account);
        user.addAccount(account);
        accountCount++;

        return account;
    }

    public Account findAccountById(Integer accountId) {
        Account account = accounts.get(accountId);
        if (account == null) {
            throw new IllegalArgumentException("Account with id=" + accountId + " not found");
        }
        return account;
    }

    public Account deposit(Integer accountId, Integer amount) {
        Account account = findAccountById(accountId);
        checkPositiveAmount(amount);
        int currentAmount = account.getMoneyAmount();

        if (amount > Integer.MAX_VALUE - currentAmount) {
            throw new IllegalArgumentException("Amount cannot be greater than the maximum allowed amount");
        }

        account.setMoneyAmount(currentAmount + amount);
        return account;
    }

    public Account withdraw(Integer accountId, Integer amount) {
        Account account = findAccountById(accountId);
        checkPositiveAmount(amount);
        int currentAmount = account.getMoneyAmount();

        if (amount > currentAmount) {
            throw new IllegalStateException(
                    "Error: insufficient funds on account id="
                    + accountId + ", moneyAmount=" + currentAmount + ", attempted withdraw=" + amount
            );
        }
        account.setMoneyAmount(currentAmount - amount);
        return account;
    }

    public void transfer(Integer sourceAccountId, Integer targetAccountId, Integer amount) {
        Account sourceAccount = findAccountById(sourceAccountId);
        Account targetAccount = findAccountById(targetAccountId);

        int sourceAmount = sourceAccount.getMoneyAmount();
        int targetAmount = targetAccount.getMoneyAmount();

        checkPositiveAmount(amount);
        if (sourceAccount == targetAccount) {
            throw new IllegalArgumentException("Source and target account id must be different");
        }

        if (amount > sourceAmount) {
            throw new IllegalStateException(
                    "Error: insufficient funds on account id="
                            + sourceAccountId + ", moneyAmount=" + sourceAmount + ", attempted withdraw=" + amount
            );
        }

        if (amount > Integer.MAX_VALUE - targetAmount) {
            throw new IllegalArgumentException("Amount cannot be greater than the maximum allowed amount");
        }

        double commission = 0;
        if (sourceAccount.getUserId() != targetAccount.getUserId()) {
            commission = accountProperties.getTransferCommission();
        }

        sourceAccount.setMoneyAmount(sourceAmount - amount);
        targetAccount.setMoneyAmount((int) (targetAmount + (amount * (1 - commission))));
    }

    public Account close(Integer accountId) {
        Account account = findAccountById(accountId);
        int userId = account.getUserId();
        int minAccountId = accounts.values().stream()
                .filter(ac -> ac.getUserId() == userId && ac.getId() != accountId)
                .mapToInt(Account::getId)
                .min()
                .orElseThrow(() -> new IllegalArgumentException("Cannot close an account with id=" + accountId
                        + " because it's the user's (id=" + userId + ") only account."
                ));

        transfer(accountId, minAccountId, account.getMoneyAmount());
        accounts.remove(accountId);
        return account;
    }

    public void checkPositiveAmount(Integer amount) {
        if (amount < 1) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
    }
}
