// 2. Продемонстрировать работу следующих методов
// a. Добавление элемента с консоли (нельзя добавлять дубликаты)
// b. Удаление элемента
// c. Вывод размера
// d. Вывод элементов TreeSet
// e. Получить наименьший и наибольший элемент
// f. Получить элементы, которые меньше (больше) текущего

import java.util.Scanner;
import java.util.TreeSet;

public class tsk42 {
    public static void main(String[] args) {
        TreeSet<String> treeSet = new TreeSet<>();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("\nМеню:");
            System.out.println("1. Добавить элемент");
            System.out.println("2. Удалить элемент");
            System.out.println("3. Показать размер TreeSet");
            System.out.println("4. Показать все элементы");
            System.out.println("5. Получить наименьший и наибольший элемент");
            System.out.println("6. Получить элементы меньше/больше заданного");
            System.out.println("7. Выход");
            System.out.print("Выберите действие (1-7): ");
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    System.out.print("Введите элемент для добавления: ");
                    String itemToAdd = scanner.nextLine();
                    if (treeSet.add(itemToAdd)) {
                        System.out.println("Элемент добавлен.");
                    } else {
                        System.out.println("Элемент уже существует.");
                    }
                    break;
                case "2":
                    System.out.print("Введите элемент для удаления: ");
                    String itemToRemove = scanner.nextLine();
                    if (treeSet.remove(itemToRemove)) {
                        System.out.println("Элемент удалён.");
                    } else {
                        System.out.println("Элемент не найден.");
                    }
                    break;
                case "3":
                    System.out.println("Размер TreeSet: " + treeSet.size());
                    break;
                case "4":
                    System.out.println("Элементы TreeSet (отсортированы): " + treeSet);
                    break;
                case "5":
                    if (!treeSet.isEmpty()) {
                        System.out.println("Наименьший элемент: " + treeSet.first());
                        System.out.println("Наибольший элемент: " + treeSet.last());
                    } else {
                        System.out.println("TreeSet пуст.");
                    }
                    break;
                case "6":
                    if (treeSet.isEmpty()) {
                        System.out.println("TreeSet пуст.");
                        break;
                    }
                    System.out.print("Введите число: ");
                    String base = scanner.nextLine();
                    System.out.println("Элементы меньше \"" + base + "\": " + treeSet.headSet(base));
                    System.out.println("Элементы больше \"" + base + "\": " + treeSet.tailSet(base, false));
                    break;
                case "7": // Выход
                    running = false;
                    System.out.println("Выход из программы.");
                    break;
                default:
                    System.out.println("Неверный ввод. Попробуйте снова.");
            }
        }
    }
}
