package practice23.task1;

import java.util.Arrays;
import java.util.NoSuchElementException;

public final class ArrayQueueModule {
    // Инвариант: elements != null; 0 <= head < elements.length; элементы самой очереди (занятые ячейки) не равны null.
    // 0 <= size <= elements.length; элементы очереди идут от head циклически.
    private static Object[] elements = new Object[16];
    private static int head = 0;
    private static int size = 0;

    private ArrayQueueModule() { }

    // Предусловие: element != null. Постусловие: элемент добавлен в конец, size увеличен на 1.
    public static void enqueue(Object element) {
        if (element == null) throw new IllegalArgumentException("Нельзя добавить null.");
        ensureCapacity();
        elements[(head + size) % elements.length] = element;
        size++;
    }

    // Предусловие: очередь не пуста. Постусловие: возвращён первый элемент, очередь не изменяется.
    public static Object element() {
        if (size == 0) throw new NoSuchElementException("Очередь пуста.");
        return elements[head];
    }

    // Предусловие: очередь не пуста. Постусловие: первый элемент удалён, size уменьшен на 1.
    public static Object dequeue() {
        Object result = element();
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;
        if (size == 0) head = 0;
        return result;
    }

    // Предусловие: нет. Постусловие: возвращён размер, очередь не изменена.
    public static int size() { return size; }
    // Предусловие: нет. Постусловие: возвращено size == 0, очередь не изменена.
    public static boolean isEmpty() { return size == 0; }

    // Предусловие: нет. Постусловие: очередь пуста, size равен 0.
    public static void clear() {
        Arrays.fill(elements, null);
        head = 0;
        size = 0;
    }

    private static void ensureCapacity() {
        if (size == elements.length) {
            Object[] bigger = new Object[elements.length * 2];
            for (int i = 0; i < size; i++) bigger[i] = elements[(head + i) % elements.length];
            elements = bigger;
            head = 0;
        }
    }
}
