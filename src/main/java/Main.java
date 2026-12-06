import account.AccountProperties;
import config.ApplicationConfiguration;
import console.ConsoleInput;
import console.OperationsConsoleListener;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(ApplicationConfiguration.class);
        OperationsConsoleListener operationsConsoleListener = context.getBean(OperationsConsoleListener.class);
        operationsConsoleListener.run();

//        AccountProperties accountProperties = context.getBean(AccountProperties.class);
//        System.out.println(accountProperties.getDefaultAmount());
//        System.out.println(accountProperties.getTransferCommission());


    }
}
