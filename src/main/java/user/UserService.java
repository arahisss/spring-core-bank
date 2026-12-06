package user;

import account.AccountService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

// сервис управления пользователями: создание, поиск по ID,
//получение списка
@Service
public class UserService {
    private final AccountService accountService;
    private final Map<Integer, User> users;
    private Integer userCount;

    public UserService(AccountService accountService) {
        this.accountService = accountService;
        this.users = new HashMap<>();
        userCount = 1;
//        users.forEach(user ->
//                this.usersMap.put(userCount++, user)
//        );
    }

    public User createUser(String login) {
        User user = new User(userCount, login);
        users.put(userCount, user);
        accountService.createAccount(user);
        userCount++;
        return user;
    }

    public User findById(Integer id) {
        return users.get(id);
    }

    public boolean existsByLogin(String login) {
        return users.values().stream().anyMatch(user -> user.getLogin().toLowerCase().equals(login));
    }

    public Map<Integer, User> getAllUsers() {
        return users;
    }
}
