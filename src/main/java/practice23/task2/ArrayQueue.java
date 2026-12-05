package practice23.task2;

import java.util.Arrays;

public class ArrayQueue<E> extends AbstractQueue<E> {
    private Object[] elements = new Object[16];
    private int head;

    @Override
    protected void enqueueImpl(E element) {
        ensureCapacity();
        elements[(head + size) % elements.length] = element;
    }

    @Override
    @SuppressWarnings("unchecked")
    protected E elementImpl() { return (E) elements[head]; }

    @Override
    protected E dequeueImpl() {
        E result = elementImpl();
        elements[head] = null;
        head = (head + 1) % elements.length;
        if (size == 1) head = 0;
        return result;
    }

    @Override
    protected void clearImpl() {
        Arrays.fill(elements, null);
        head = 0;
    }

    private void ensureCapacity() {
        if (size == elements.length) {
            Object[] bigger = new Object[elements.length * 2];
            for (int i = 0; i < size; i++) {
                bigger[i] = elements[(head + i) % elements.length];
            }
            elements = bigger;
            head = 0;
        }
    }
}
