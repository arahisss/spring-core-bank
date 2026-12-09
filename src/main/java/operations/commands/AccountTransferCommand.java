package operations.commands;

import account.AccountService;
import console.ConsoleInput;
import operations.ConsoleOperationType;
import operations.OperationCommand;
import org.springframework.stereotype.Component;

@Component
public class AccountTransferCommand implements OperationCommand {
    private final ConsoleInput consoleInput;
    private final AccountService accountService;

    public AccountTransferCommand(ConsoleInput consoleInput, AccountService accountService) {
        this.consoleInput = consoleInput;
        this.accountService = accountService;
    }

    @Override
    public void execute() {
        System.out.println("Enter source account id:");
        Integer sourceAccountId = consoleInput.inputPositiveInteger();
        if (sourceAccountId == null) {
            return;
        }

        System.out.println("Enter target account id:");
        Integer targetAccountId = consoleInput.inputPositiveInteger();
        if (targetAccountId == null) {
            return;
        }

        System.out.println("Enter amount:");
        Integer amount = consoleInput.inputPositiveInteger();
        if (amount == null) {
            return;
        }

        try {
            accountService.transfer(sourceAccountId, targetAccountId, amount);
            System.out.println("Transfer completed from account " + sourceAccountId + " to account " + targetAccountId);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public ConsoleOperationType getOperationType() {
        return ConsoleOperationType.ACCOUNT_TRANSFER;
    }
}
