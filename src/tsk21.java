// 1. Элементы целочисленного массива записать в очередь.
// Написать функцию извлечения элементов из очереди до тех пор,
// пока первый элемент очереди не станет четным.

import java.util.ArrayDeque;
import java.util.Deque;

public class tsk21 {
    // запись элементов массива в очередь
    public static Deque<Integer> fillQueue(int[] array) {
        Deque<Integer> queue = new ArrayDeque<>();
        for (int num : array) {
            queue.addLast(num); // добавление в конец очереди
        }
        return queue;
    }
    // извлечение элементов до чётного
    public static void even(Deque<Integer> queue) {
        while (!queue.isEmpty() && queue.peekFirst() % 2 != 0) {
            int removed = queue.pollFirst();
        }
    }
    public static void main(String[] args) {
        int[] inputArray = {3, 7, 5, 9, 4, 6};
        Deque<Integer> queue = fillQueue(inputArray);
        System.out.println("Очередь: " + queue);
        even(queue);
        System.out.println("Новая очередь: " + queue);
    }
}
