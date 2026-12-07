package operations.commands;

import account.AccountService;
import console.ConsoleInput;
import operations.ConsoleOperationType;
import operations.OperationCommand;
import org.springframework.stereotype.Component;
import user.User;
import user.UserService;

@Component
public class AccountCreateCommand implements OperationCommand {
    private final ConsoleInput consoleInput;
    private final AccountService accountService;
    private final UserService userService;

    public AccountCreateCommand(
            ConsoleInput consoleInput,
            AccountService accountService,
            UserService userService
    ) {
        this.consoleInput = consoleInput;
        this.accountService = accountService;
        this.userService = userService;
    }

    @Override
    public void execute() {
        System.out.println("Enter user id:");
        Integer userId = consoleInput.inputPositiveInteger();

        if (userId != null) {
            User user = userService.findById(userId);
            if (user != null) {
                var account = accountService.createAccount(user);
                System.out.println("Account created: " + account.toString());
            } else {
                System.out.println("User with id=" + userId + " not found");
            }
        }
    }

    @Override
    public ConsoleOperationType getOperationType() {
        return ConsoleOperationType.ACCOUNT_CREATE;
    }
}
