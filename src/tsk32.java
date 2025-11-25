// 2. Продемонстрировать работу следующих методов
// a. Добавление элемента с консоли (нельзя добавлять дубликаты)
// b. Удаление элемента
// c. Вывод размера
// d. Вывод элементов HashSet
// e. Очистить HashSet

import java.util.HashSet;
import java.util.Scanner;

public class tsk32 {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("\nМеню:");
            System.out.println("1. Добавить элемент");
            System.out.println("2. Удалить элемент");
            System.out.println("3. Показать размер HashSet");
            System.out.println("4. Показать все элементы");
            System.out.println("5. Очистить HashSet");
            System.out.println("6. Выход");
            System.out.print("Выберите действие (1-6): ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Введите элемент для добавления: ");
                    String itemToAdd = scanner.nextLine();
                    if (set.add(itemToAdd)) {
                        System.out.println("Элемент добавлен.");
                    } else {
                        System.out.println("Элемент уже существует.");
                    }
                    break;
                case "2":
                    System.out.print("Введите элемент для удаления: ");
                    String itemToRemove = scanner.nextLine();
                    if (set.remove(itemToRemove)) {
                        System.out.println("Элемент удалён.");
                    } else {
                        System.out.println("Элемент не найден.");
                    }
                    break;
                case "3":
                    System.out.println("Размер HashSet: " + set.size());
                    break;
                case "4":
                    System.out.println("Элементы HashSet: " + set);
                    break;
                case "5":
                    set.clear();
                    System.out.println("HashSet очищен.");
                    break;
                case "6":
                    running = false;
                    System.out.println("Выход из программы.");
                    break;
                default:
                    System.out.println("Неверный ввод. Попробуйте снова.");
            }
        }
    }
}
