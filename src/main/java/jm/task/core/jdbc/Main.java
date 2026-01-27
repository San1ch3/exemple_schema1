package jm.task.core.jdbc;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.service.UserServiceImpl;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        UserService userService = new UserServiceImpl();

        userService.createUsersTable();

        userService.saveUser("Nick", "Martin", (byte) 15);
        System.out.println("Пользователь с именем - Nick добавлен в базу данных");

        userService.saveUser("Anna", "Kim", (byte) 23);
        System.out.println("Пользователь с именем - Anna добавлен в базу данных");

        userService.saveUser("Mark", "Lee", (byte) 30);
        System.out.println("Пользователь с именем - Mark добавлен в базу данных");

        userService.saveUser("John", "Smith", (byte) 41);
        System.out.println("Пользователь с именем - John добавлен в базу данных");

        List<User> users = userService.getAllUsers();
        for (User user : users) {
            System.out.println(user);
        }

        userService.cleanUsersTable();
        userService.dropUsersTable();
    }
}
