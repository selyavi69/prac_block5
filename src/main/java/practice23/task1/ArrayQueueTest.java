package practice23.task1;

public class ArrayQueueTest {
    public static void main(String[] args) {
        ArrayQueue queue = new ArrayQueue();
        queue.enqueue(1); queue.enqueue(2);
        check(queue.size() == 2 && queue.element().equals(1), "ArrayQueue enqueue/element");
        check(queue.dequeue().equals(1) && queue.dequeue().equals(2) && queue.isEmpty(), "ArrayQueue dequeue");

        ArrayQueueADT adt = new ArrayQueueADT();
        ArrayQueueADT.enqueue(adt, "a"); ArrayQueueADT.enqueue(adt, "b");
        check(ArrayQueueADT.dequeue(adt).equals("a") && ArrayQueueADT.element(adt).equals("b"), "ArrayQueueADT");
        ArrayQueueADT.clear(adt);
        check(ArrayQueueADT.isEmpty(adt), "ArrayQueueADT clear");

        ArrayQueueModule.clear();
        ArrayQueueModule.enqueue(10); ArrayQueueModule.enqueue(20);
        check(ArrayQueueModule.dequeue().equals(10) && ArrayQueueModule.element().equals(20), "ArrayQueueModule");
        ArrayQueueModule.clear();
        testGrowth();
        System.out.println("Проверки очередей задания 1 пройдены.");
    }

    private static void testGrowth() {
        ArrayQueue queue = new ArrayQueue();
        ArrayQueueADT adt = new ArrayQueueADT();
        ArrayQueueModule.clear();
        for (int i = 0; i < 16; i++) {
            queue.enqueue(i);
            ArrayQueueADT.enqueue(adt, i);
            ArrayQueueModule.enqueue(i);
        }
        for (int i = 0; i < 10; i++) {
            check(queue.dequeue().equals(i), "ArrayQueue FIFO");
            check(ArrayQueueADT.dequeue(adt).equals(i), "ADT FIFO");
            check(ArrayQueueModule.dequeue().equals(i), "Module FIFO");
        }
        for (int i = 16; i < 100; i++) {
            queue.enqueue(i);
            ArrayQueueADT.enqueue(adt, i);
            ArrayQueueModule.enqueue(i);
        }
        for (int i = 10; i < 100; i++) {
            check(queue.dequeue().equals(i), "ArrayQueue growth");
            check(ArrayQueueADT.dequeue(adt).equals(i), "ADT growth");
            check(ArrayQueueModule.dequeue().equals(i), "Module growth");
        }
        check(queue.isEmpty() && ArrayQueueADT.isEmpty(adt) && ArrayQueueModule.isEmpty(), "empty");
        queue.clear();
        ArrayQueueADT.clear(adt);
        ArrayQueueModule.clear();
    }

    private static void check(boolean ok, String name) {
        if (!ok) throw new AssertionError("Проверка не пройдена: " + name);
    }
}
