package practice23.task2;

public class LinkedQueueTest {
    public static void main(String[] args) {
        test(new LinkedQueue<>());
        test(new ArrayQueue<>());
        System.out.println("Проверки обеих реализаций очереди пройдены.");
    }

    private static void test(Queue<Integer> queue) {
        queue.enqueue(1); queue.enqueue(2); queue.enqueue(3);
        check(queue.size() == 3 && queue.element() == 1, "enqueue/element/size");
        check(queue.dequeue() == 1 && queue.dequeue() == 2, "dequeue order");
        queue.clear();
        check(queue.isEmpty() && queue.size() == 0, "clear");
        queue.enqueue(4);
        check(queue.element() == 4, "enqueue after clear");
        queue.clear();
        for (int i = 0; i < 100; i++) queue.enqueue(i);
        for (int i = 0; i < 100; i++) check(queue.dequeue() == i, "FIFO/growth");
        check(queue.isEmpty(), "empty after dequeue");
        try {
            queue.dequeue();
            throw new AssertionError("Expected empty queue error");
        } catch (java.util.NoSuchElementException expected) { }
        try {
            queue.enqueue(null);
            throw new AssertionError("Expected null element error");
        } catch (IllegalArgumentException expected) { }
    }

    private static void check(boolean ok, String name) {
        if (!ok) throw new AssertionError("Проверка не пройдена: " + name);
    }
}
