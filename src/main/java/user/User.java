package user;

import account.Account;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class User {
    private int id;
    private String login;
    private List<Account> accounts = new ArrayList<>();

    public User(int id, String login) {
        this.id = id;
        this.login = login;
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public void setAccounts(List<Account> accounts) {
        this.accounts = accounts;
    }

    public void removeAccount(Account account) {
        accounts.remove(account);
    }

    @Override
    public String toString() {
        return "User{id=" + id + ", login='" + login + "', accounts=[" +
                accounts.stream().map(Account::toString).collect(Collectors.joining(", ")) + "]}";
    }
}
