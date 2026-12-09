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
        consoleInput.printMenu();
        while (true) {
            System.out.println("\nEnter command:");
            String inputCommand = consoleInput.inputString();

            if (inputCommand == null) {
                System.out.println("MiniBank stopped.");
                break;
            }
            if (inputCommand.isEmpty()) {
                continue;
            }
            try {
                ConsoleOperationType operationType
                        = ConsoleOperationType.valueOf(inputCommand.toUpperCase());
                runCommand(operationType);

                if (operationType == ConsoleOperationType.EXIT) {
                    break;
                }
            } catch (IllegalArgumentException exception) {
                System.out.println("Invalid command. Please try again.");
            }
        }
    }

    public void runCommand(ConsoleOperationType operationType) {
        commandMap.get(operationType).execute();
    }
}
