package intensive2.homework2;

import intensive2.homework2.dao.UserDAO;
import intensive2.homework2.dao.UserDAOImpl;
import intensive2.homework2.entity.User;
import intensive2.homework2.util.HibernateUtil;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        UserDAO userDAO = new UserDAOImpl();
        Scanner sc = new Scanner(System.in);

        try {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt(sc, "Выберите операцию: ");

                switch (choice) {
                    case 1 -> {
                        System.out.print("Введите имя: ");
                        String name = sc.next().trim();
                        System.out.print("Введите email: ");
                        String email = sc.next().trim();
                        int age = readInt(sc, "Введите возраст: ");
                        User user = new User(name, email, age);
                        userDAO.create(user);
                        System.out.println("Создан: " + user);
                    }
                    case 2 -> {
                        int id = readInt(sc, "Введите id: ");
                        User found = userDAO.findById(id);
                        if (found != null) {
                            System.out.println("Найден: " + found);
                        } else {
                            System.out.println("Пользователь с id=" + id + " не найден");
                        }
                    }
                    case 3 -> {
                        List<User> users = userDAO.findAll();
                        if (users.isEmpty()) {
                            System.out.println("Список пуст");
                        } else {
                            users.forEach(System.out::println);
                        }
                    }
                    case 4 -> {
                        int id = readInt(sc, "Введите id для обновления: ");
                        User existing = userDAO.findById(id);
                        if (existing == null) {
                            System.out.println("Пользователь с id=" + id + " не найден");
                            break;
                        }
                        System.out.print("Новое имя (текущее: " + existing.getName() + "): ");
                        String name = sc.next().trim();
                        if (!name.isEmpty()) existing.setName(name);
                        System.out.print("Новый email (текущий: " + existing.getEmail() + "): ");
                        String email = sc.next().trim();
                        if (!email.isEmpty()) existing.setEmail(email);
                        System.out.print("Новый возраст (текущий: " + existing.getAge() + "): ");
                        String ageStr = sc.next().trim();
                        if (!ageStr.isEmpty()) existing.setAge(Integer.parseInt(ageStr));
                        userDAO.update(existing);
                        System.out.println("Обновлён: " + existing);
                    }
                    case 5 -> {
                        int id = readInt(sc, "Введите id для удаления: ");
                        userDAO.delete(id);
                        System.out.println("Удаление выполнено");
                    }
                    case 6 -> {
                        System.out.println("Выход...");
                        running = false;
                    }
                    default -> System.out.println("Неверная команда.");
                }
            }
        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        } finally {
            sc.close();
            HibernateUtil.shutdown();
        }
    }

    private static void printMenu() {
        System.out.println("1. CREATE");
        System.out.println("2. READ по id");
        System.out.println("3. READ всех");
        System.out.println("4. UPDATE");
        System.out.println("5. DELETE");
        System.out.println("6. EXIT");
    }

    private static int readInt(Scanner sc, String command) {
        while (true) {
            System.out.print(command);
            try {
                return Integer.parseInt(sc.next().trim());
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число.");
            }
        }
    }
}
