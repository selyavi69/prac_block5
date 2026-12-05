package practice23.task2;

public class LinkedQueue<E> extends AbstractQueue<E> {
    private static class Node<E> {
        private final E value;
        private Node<E> next;
        private Node(E value) { this.value = value; }
    }

    private Node<E> head;
    private Node<E> tail;

    @Override
    protected void enqueueImpl(E element) {
        Node<E> node = new Node<>(element);
        if (tail == null) head = node;
        else tail.next = node;
        tail = node;
    }

    @Override
    protected E elementImpl() { return head.value; }

    @Override
    protected E dequeueImpl() {
        E result = head.value;
        head = head.next;
        if (head == null) tail = null;
        return result;
    }

    @Override
    protected void clearImpl() {
        head = null;
        tail = null;
    }
}
