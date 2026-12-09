package operations.commands;

import operations.ConsoleOperationType;
import operations.OperationCommand;
import org.springframework.stereotype.Component;
import user.User;
import user.UserService;

import java.util.Map;

@Component
public class ShowAllUsersCommand implements OperationCommand {
    private final UserService userService;

    public ShowAllUsersCommand(UserService userService) {
        this.userService = userService;
    }

    @Override
    public void execute() {
        Map<Integer, User> users = userService.getAllUsers();
        for (Map.Entry<Integer, User> entry : users.entrySet()) {
            System.out.println(entry.getValue().toString());
        }
    }

    @Override
    public ConsoleOperationType getOperationType() {
        return ConsoleOperationType.SHOW_ALL_USERS;
    }
}
