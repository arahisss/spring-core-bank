package operations.commands;

import account.AccountService;
import console.ConsoleInput;
import operations.ConsoleOperationType;
import operations.OperationCommand;
import org.springframework.stereotype.Component;

@Component
public class AccountDepositCommand implements OperationCommand {
    private final ConsoleInput consoleInput;
    private final AccountService accountService;

    public AccountDepositCommand(AccountService accountService, ConsoleInput consoleInput) {
        this.consoleInput = consoleInput;
        this.accountService = accountService;
    }

    public void execute() {
        System.out.println("Enter account id:");
        Integer accountId = consoleInput.inputInteger();

        if (accountId != null) {
            var account = accountService.getAccount(accountId);
            if (account != null) {
                System.out.println("Enter amount:");
                Integer amount = consoleInput.inputInteger();

                if (amount != null) {
                    try {
                        accountService.deposit(accountId, amount);
                        System.out.println("Deposited " + amount + " to account " + accountId + ". New balance: " + account.getMoneyAmount());
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                }
            } else {
                System.out.println("Account with id=" + accountId + " not found");
            }
        }
    }

    @Override
    public ConsoleOperationType getOperationType() {
        return ConsoleOperationType.ACCOUNT_DEPOSIT;
    }
}
