package console;

import org.springframework.stereotype.Component;
import java.util.Scanner;

@Component
public class ConsoleInput {
    private final Scanner scanner = new Scanner(System.in);

    public Integer inputInteger() {
        Integer input = null;
        try {
            input = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException  e) {
            System.out.println("Invalid input! Id should be an integer");
        }
        return input;
    }

    public String inputString() {
        String inputString = scanner.nextLine().trim();
        return checkEmptyInput(inputString) ? inputString : null;
    }

    public boolean checkEmptyInput(String input) {
        if (input.isEmpty()) {
            System.out.println("Invalid input! Command can't be empty");
            return false;
        }
        return true;
    }
}
