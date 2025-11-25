// 3. Даны две непустые очереди.
// Элементы каждой из очередей упорядочены по возрастанию.
// Объединить очереди в одну с сохранением упорядоченности элементов.

import java.util.ArrayDeque;
import java.util.Deque;

public class tsk23 {
    // объединяет две отсортированные очереди в одну отсортированную
    public static Deque<Integer> merge(Deque<Integer> q1, Deque<Integer> q2) {
        Deque<Integer> result = new ArrayDeque<>();
        while (!q1.isEmpty() && !q2.isEmpty()) {
            if (q1.peekFirst() <= q2.peekFirst()) {
                result.addLast(q1.pollFirst());
            } else {
                result.addLast(q2.pollFirst());
            }
        }
        // оставшиеся элементы (если одна из очередей закончилась)
        while (!q1.isEmpty()) {
            result.addLast(q1.pollFirst());
        }
        while (!q2.isEmpty()) {
            result.addLast(q2.pollFirst());
        }
        return result;
    }
    public static void main(String[] args) {
        Deque<Integer> queue1 = new ArrayDeque<>();
        Deque<Integer> queue2 = new ArrayDeque<>();
        queue1.addLast(1); queue2.addLast(2);
        queue1.addLast(4); queue2.addLast(3);
        queue1.addLast(7); queue2.addLast(6);
        queue2.addLast(8);
        System.out.println("Первая очередь: " + queue1);
        System.out.println("Вторая очередь: " + queue2);
        Deque<Integer> mergedQueue = merge(queue1, queue2);
        System.out.println("Объединённая очередь: " + mergedQueue);
    }
}
