package jm.task.core.jdbc;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.service.UserServiceImpl;
import jm.task.core.jdbc.util.Util;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        UserService userService = new UserServiceImpl();
        
        userService.createUsersTable();
        
        userService.saveUser("Анна", "Иванова", (byte) 25);
        userService.saveUser("Петр", "Петров", (byte) 30);
        userService.saveUser("Мария", "Сидорова", (byte) 22);
        userService.saveUser("Алексей", "Козлов", (byte) 35);
        
        List<User> users = userService.getAllUsers();
        for (User user : users) {
            System.out.println(user);
        }
        
        userService.cleanUsersTable();
        userService.dropUsersTable();
        
        Util.closeSessionFactory();
    }
}
