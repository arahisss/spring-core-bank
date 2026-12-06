package console;

import operations.ConsoleOperationType;
import operations.OperationCommand;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


@Component
public class ConsoleInput {
    private final Scanner scanner = new Scanner(System.in);

    public String inputString() {
        String inputString = scanner.nextLine().trim();
        return checkEmptyInput(inputString) ? inputString : null;
    }

    public boolean checkEmptyInput(String input) {
        if (input.isEmpty()) {
            System.out.println("Command can't be empty");
            return false;
        }
        return true;
    }
}
