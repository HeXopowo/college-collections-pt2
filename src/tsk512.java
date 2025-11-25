// 1. Создайте экземпляр класса HashMap. Добавьте в него 5-10 элементов (планеты, страны, книги и т.д.)
// 2. Продемонстрировать работу следующих методов
// a. Добавление элемента с консоли
// b. Удаление элемента
// c. Вывод размера
// d. Замена элемента
// e. Вывод всех ключей
// f. Вывод всех значений

import java.util.HashMap;
import java.util.Scanner;
import java.util.Set;

public class tsk512 {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Германия"); map.put(2, "Франция");
        map.put(3, "Япония"); map.put(4, "Бразилия");
        map.put(5, "Канада"); map.put(6, "Россия");
        System.out.println("Начальный HashMap: " + map);
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("\nМеню:");
            System.out.println("1. Добавить элемент");
            System.out.println("2. Удалить элемент");
            System.out.println("3. Показать размер HashMap");
            System.out.println("4. Заменить значение по ключу");
            System.out.println("5. Вывести все ключи");
            System.out.println("6. Вывести все значения");
            System.out.println("7. Выход");
            System.out.print("Выберите действие (1-7): ");
            String choice = scanner.nextLine();
            switch (choice) {
                case "1": {
                    try {
                        System.out.print("Введите ключ (целое число): ");
                        int key = Integer.parseInt(scanner.nextLine());
                        System.out.print("Введите значение: ");
                        String value = scanner.nextLine();

                        if (map.containsKey(key)) {
                            System.out.println("Ключ уже существует. Используйте пункт 4 для замены значения.");
                        } else {
                            map.put(key, value);
                            System.out.println("Элемент добавлен.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Некорректный формат ключа.");
                    }
                    break;
                }
                case "2": {
                    // Удаление элемента
                    try {
                        System.out.print("Введите ключ для удаления: ");
                        int key = Integer.parseInt(scanner.nextLine());
                        if (map.remove(key) != null) {
                            System.out.println("Элемент удален.");
                        } else {
                            System.out.println("Ключ не найден.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Некорректный формат ключа.");
                    }
                    break;
                }
                case "3": {
                    System.out.println("Размер HashMap: " + map.size());
                    break;
                }
                case "4": {
                    try {
                        System.out.print("Введите ключ для замены: ");
                        int key = Integer.parseInt(scanner.nextLine());
                        if (map.containsKey(key)) {
                            System.out.print("Введите новое значение: ");
                            String newValue = scanner.nextLine();
                            map.put(key, newValue);
                            System.out.println("Значение заменено.");
                        } else {
                            System.out.println("Ключ не найден.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Некорректный формат ключа.");
                    }
                    break;
                }
                case "5": {
                    Set<Integer> keys = map.keySet();
                    System.out.println("Все ключи: " + keys);
                    break;
                }
                case "6": {
                    System.out.println("Все значения: " + map.values());
                    break;
                }
                case "7": {
                    running = false;
                    System.out.println("Выход из программы.");
                    break;
                }
                default:
                    System.out.println("Неверный ввод. Попробуйте снова.");
            }
        }
    }
}