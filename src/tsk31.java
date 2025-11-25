// 1. Создайте экземпляр класса HashSet.
// Добавьте в него 5-10 элементов (планеты, страны, книги и т.д.)

import java.util.HashSet;
public class tsk31 {
    public static void main(String[] args) {
        HashSet<String> items = new HashSet<>();
        items.add("Меркурий"); items.add("Венера");
        items.add("Земля"); items.add("Марс");
        items.add("Юпитер"); items.add("Сатурн");
        items.add("Уран"); items.add("Нептун");
        System.out.println("Элементы HashSet:");
        for (String item : items) {
            System.out.println(item);
        }
    }
}
