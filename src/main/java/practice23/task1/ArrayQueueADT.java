package practice23.task1;

import java.util.Arrays;
import java.util.NoSuchElementException;

public class ArrayQueueADT {
    // Инвариант: elements != null; 0 <= head < elements.length; элементы самой очереди (занятые ячейки) не равны null.
    // 0 <= size <= elements.length; элементы очереди идут от head циклически.
    private Object[] elements = new Object[16];
    private int head = 0;
    private int size = 0;

    // Предусловие: queue и element не равны null. Постусловие: element добавлен в конец, size увеличен на 1, порядок остальных сохранён.
    public static void enqueue(ArrayQueueADT queue, Object element) {
        checkElement(queue, element);
        queue.ensureCapacity();
        queue.elements[(queue.head + queue.size) % queue.elements.length] = element;
        queue.size++;
    }

    // Предусловие: queue != null, очередь не пуста. Постусловие: возвращён первый элемент, очередь не изменяется.
    public static Object element(ArrayQueueADT queue) {
        checkQueue(queue);
        if (queue.size == 0) throw new NoSuchElementException("Очередь пуста.");
        return queue.elements[queue.head];
    }

    // Предусловие: queue != null, очередь не пуста. Постусловие: возвращён и удалён первый элемент, size уменьшен на 1, порядок остальных сохранён.
    public static Object dequeue(ArrayQueueADT queue) {
        Object result = element(queue);
        queue.elements[queue.head] = null;
        queue.head = (queue.head + 1) % queue.elements.length;
        queue.size--;
        if (queue.size == 0) queue.head = 0;
        return result;
    }

    // Предусловие: queue != null. Постусловие: возвращён размер, очередь не изменена.
    public static int size(ArrayQueueADT queue) { checkQueue(queue); return queue.size; }
    // Предусловие: queue != null. Постусловие: возвращено size == 0, очередь не изменена.
    public static boolean isEmpty(ArrayQueueADT queue) { return size(queue) == 0; }

    // Предусловие: queue != null. Постусловие: переданная очередь пуста.
    public static void clear(ArrayQueueADT queue) {
        checkQueue(queue);
        Arrays.fill(queue.elements, null);
        queue.head = 0;
        queue.size = 0;
    }

    private static void checkQueue(ArrayQueueADT queue) {
        if (queue == null) throw new IllegalArgumentException("Очередь не задана.");
    }

    private static void checkElement(ArrayQueueADT queue, Object element) {
        checkQueue(queue);
        if (element == null) throw new IllegalArgumentException("Нельзя добавить null.");
    }

    private void ensureCapacity() {
        if (size == elements.length) {
            Object[] bigger = new Object[elements.length * 2];
            for (int i = 0; i < size; i++) bigger[i] = elements[(head + i) % elements.length];
            elements = bigger;
            head = 0;
        }
    }
}
