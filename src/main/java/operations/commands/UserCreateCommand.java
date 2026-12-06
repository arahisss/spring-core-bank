package operations.commands;

import console.ConsoleInput;
import console.OperationsConsoleListener;
import operations.ConsoleOperationType;
import operations.OperationCommand;
import org.springframework.stereotype.Component;

@Component
public class UserCreateCommand implements OperationCommand {
    private final ConsoleInput consoleInput;

    public UserCreateCommand(ConsoleInput consoleInput) {
        this.consoleInput = consoleInput;
    }

    @Override
    public void execute() {
        System.out.println("Enter login:");
        String name = consoleInput.inputString();

        if (name != null) {
            // вызов UserService
        }
    }

    @Override
    public ConsoleOperationType getOperationType() {
        return ConsoleOperationType.USER_CREATE;
    }
}
