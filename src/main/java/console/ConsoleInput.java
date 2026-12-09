package console;

import operations.ConsoleOperationType;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.stream.Collectors;

@Component
public class ConsoleInput {
    private final Scanner scanner = new Scanner(System.in);

    public Integer inputPositiveInteger() {
        try {
            int input = Integer.parseInt(scanner.nextLine().trim());
            if (input < 1) {
                throw new InputMismatchException("Value must be greater than zero");
            }
            return input;
        } catch (NumberFormatException  e) {
            System.out.println("Invalid input! Value should be an integer");
        } catch (InputMismatchException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    public String inputString() {
        if (!scanner.hasNextLine()) {
            return null;
        }
        String inputString = scanner.nextLine().trim();
        return checkEmptyInput(inputString) ? inputString : "";
    }

    public boolean checkEmptyInput(String input) {
        if (input.isEmpty()) {
            System.out.println("Invalid input! Command can't be empty");
            return false;
        }
        return true;
    }

    public void printMenu() {
        System.out.println("MiniBank started. Type EXIT to stop.");
        String availableCommands = Arrays.stream(ConsoleOperationType.values())
                .map(ConsoleOperationType::name)
                .collect(Collectors.joining(", "));

        System.out.println("Available commands: " + availableCommands);
    }
}
