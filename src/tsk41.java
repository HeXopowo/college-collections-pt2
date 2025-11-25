// 1. Создайте экземпляр класса TreeSet.
// Добавьте в него 5-10 элементов (планеты, страны, книги и т.д.)

import java.util.TreeSet;
public class tsk41 {
    public static void main(String[] args) {
        TreeSet<String> countries = new TreeSet<>();
        countries.add("Германия"); countries.add("Франция");
        countries.add("Япония"); countries.add("Бразилия");
        countries.add("Канада"); countries.add("Россия");
        countries.add("Индия"); countries.add("Китай");
        System.out.println("Элементы TreeSet:");
        for (String country : countries) {
            System.out.println(country);
        }
    }
}
