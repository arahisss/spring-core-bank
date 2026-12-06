package console;

import operations.ConsoleOperationType;
import operations.OperationCommand;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class OperationsConsoleListener {
    private final ConsoleInput consoleInput;
    private final Map<ConsoleOperationType, OperationCommand> commandMap;

    public OperationsConsoleListener(ConsoleInput consoleInput, List<OperationCommand> commands) {
        this.consoleInput = consoleInput;
        this.commandMap = new HashMap<>();
        commands.forEach(command ->
                this.commandMap.put(command.getOperationType(), command)
        );
    }

    public void run() {
        System.out.println("MiniBank started. Type EXIT to stop.");
        System.out.println("Available commands: USER_CREATE, SHOW_ALL_USERS, ACCOUNT_CREATE, ACCOUNT_DEPOSIT,\n" +
                "ACCOUNT_WITHDRAW, ACCOUNT_TRANSFER, ACCOUNT_CLOSE, EXIT");

        while (true) {
            System.out.println("\nEnter command:");
            String inputCommand = consoleInput.inputString();

            if (inputCommand != null) {
                try {
                    ConsoleOperationType operationType
                            = ConsoleOperationType.valueOf(inputCommand.toUpperCase());

                    if (operationType == ConsoleOperationType.EXIT) {
                        System.out.println("Exiting.");
                        break;
                    }
                    runCommand(operationType);

                } catch (IllegalArgumentException exception) {
                    System.out.println("Invalid command. Please try again.");
                }
            }
        }
    }

    public void runCommand(ConsoleOperationType operationType) {
        commandMap.get(operationType).execute(); // выполнение операции по типу ConsoleOperationType
    }
}
