// 2. Даны две непустые очереди, которые содержат одинаковое количество элементов.
// Объединить очереди в одну, в которой элементы исходных очередей чередуются.

import java.util.ArrayDeque;
import java.util.Deque;

public class tsk22 {
    // объединение двух очередей с чередованием элементов
    public static Deque<Integer> mergeAlternating(Deque<Integer> queue1, Deque<Integer> queue2) {
        Deque<Integer> mergedQueue = new ArrayDeque<>();
        while (!queue1.isEmpty() && !queue2.isEmpty()) {
            mergedQueue.addLast(queue1.pollFirst());
            mergedQueue.addLast(queue2.pollFirst());
        }
        return mergedQueue;
    }
    public static void main(String[] args) {
        Deque<Integer> queue1 = new ArrayDeque<>();
        Deque<Integer> queue2 = new ArrayDeque<>();
        queue1.addLast(1); queue2.addLast(2);
        queue1.addLast(3); queue2.addLast(4);
        queue1.addLast(5); queue2.addLast(6);
        System.out.println("Первая очередь: " + queue1);
        System.out.println("Вторая очередь: " + queue2);
        Deque<Integer> mergedQueue = mergeAlternating(queue1, queue2);
        System.out.println("Объединённая очередь: " + mergedQueue);
    }
}
