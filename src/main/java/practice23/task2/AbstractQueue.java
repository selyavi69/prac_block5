package practice23.task2;

import java.util.NoSuchElementException;

public abstract class AbstractQueue<E> implements Queue<E> {
    protected int size;

    @Override
    public void enqueue(E element) {
        if (element == null) throw new IllegalArgumentException("Нельзя добавить null.");
        enqueueImpl(element);
        size++;
    }

    @Override
    public E element() {
        checkNotEmpty();
        return elementImpl();
    }

    @Override
    public E dequeue() {
        checkNotEmpty();
        E result = dequeueImpl();
        size--;
        return result;
    }

    @Override
    public void clear() {
        clearImpl();
        size = 0;
    }

    @Override public int size() { return size; }
    @Override public boolean isEmpty() { return size == 0; }

    private void checkNotEmpty() {
        if (isEmpty()) throw new NoSuchElementException("Очередь пуста.");
    }

    protected abstract void enqueueImpl(E element);
    protected abstract E elementImpl();
    protected abstract E dequeueImpl();
    protected abstract void clearImpl();
}
