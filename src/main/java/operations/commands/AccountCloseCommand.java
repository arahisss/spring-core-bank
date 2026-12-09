package operations.commands;

import console.ConsoleInput;
import operations.ConsoleOperationType;
import operations.OperationCommand;
import org.springframework.stereotype.Component;
import user.UserService;

@Component
public class AccountCloseCommand implements OperationCommand {
    private final ConsoleInput consoleInput;
    private final UserService userService;

    public AccountCloseCommand(ConsoleInput consoleInput, UserService userService) {
        this.consoleInput = consoleInput;
        this.userService = userService;
    }

    @Override
    public void execute() {
        System.out.println("Enter account id to close:");
        Integer accountId = consoleInput.inputPositiveInteger();

        if (accountId == null) {
            return;
        }

        try {
            userService.removeAccount(accountId);
            System.out.println("Account " + accountId + " closed.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public ConsoleOperationType getOperationType() {
        return ConsoleOperationType.ACCOUNT_CLOSE;
    }
}
