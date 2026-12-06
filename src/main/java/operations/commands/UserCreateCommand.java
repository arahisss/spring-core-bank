package operations.commands;

import console.ConsoleInput;
import console.OperationsConsoleListener;
import operations.ConsoleOperationType;
import operations.OperationCommand;
import org.springframework.stereotype.Component;
import user.UserService;

@Component
public class UserCreateCommand implements OperationCommand {
    private final ConsoleInput consoleInput;
    private final UserService userService;

    public UserCreateCommand(ConsoleInput consoleInput, UserService userService) {
        this.consoleInput = consoleInput;
        this.userService = userService;
    }

    @Override
    public void execute() {
        System.out.println("Enter login:");
        String name = consoleInput.inputString();

        if (name != null) {
            if (userService.existsByLogin(name.toLowerCase())) {
                System.out.println("Login already exists!");
            } else {
                var user = userService.createUser(name);
                System.out.println("User created: " + user.toString());
            }
        }
    }

    @Override
    public ConsoleOperationType getOperationType() {
        return ConsoleOperationType.USER_CREATE;
    }
}
