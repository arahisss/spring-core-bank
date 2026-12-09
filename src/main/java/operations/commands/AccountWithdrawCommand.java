package operations.commands;

import account.AccountService;
import console.ConsoleInput;
import operations.ConsoleOperationType;
import operations.OperationCommand;
import org.springframework.stereotype.Component;

@Component
public class AccountWithdrawCommand implements OperationCommand {
    private final ConsoleInput consoleInput;
    private final AccountService accountService;

    public AccountWithdrawCommand(ConsoleInput consoleInput, AccountService accountService) {
        this.consoleInput = consoleInput;
        this.accountService = accountService;
    }

    @Override
    public void execute() {
        System.out.println("Enter account id:");
        Integer accountId = consoleInput.inputPositiveInteger();

        if (accountId == null) {
            return;
        }

        System.out.println("Enter amount:");
        Integer amount = consoleInput.inputPositiveInteger();

        if (amount != null) {
            try {
                var account = accountService.withdraw(accountId, amount);
                System.out.println("Deducted " + amount + " to account " + accountId + ". New balance: " + account.getMoneyAmount());
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println(e.getMessage());
            }
        }

    }

    @Override
    public ConsoleOperationType getOperationType() {
        return ConsoleOperationType.ACCOUNT_WITHDRAW;
    }
}
