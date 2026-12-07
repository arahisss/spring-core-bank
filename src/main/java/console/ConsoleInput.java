package console;

import org.springframework.stereotype.Component;

import java.util.InputMismatchException;
import java.util.Scanner;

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
        System.out.println("Available commands: USER_CREATE, SHOW_ALL_USERS, ACCOUNT_CREATE, ACCOUNT_DEPOSIT,\n" +
                "ACCOUNT_WITHDRAW, ACCOUNT_TRANSFER, ACCOUNT_CLOSE, EXIT");
    }
}
