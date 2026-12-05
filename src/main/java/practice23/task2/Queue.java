package practice23.task2;

/**
 * Контракт очереди: элементы хранятся в порядке FIFO (первым пришёл — первым вышел).
 * enqueue добавляет элемент в конец; element возвращает первый элемент без удаления;
 * dequeue удаляет и возвращает первый элемент. element и dequeue требуют непустую очередь.
 * enqueue требует element != null; недопустимый элемент вызывает IllegalArgumentException.
 * Для пустой очереди element и dequeue вызывают NoSuchElementException без изменения состояния.
 * size возвращает число элементов; isEmpty сообщает, пуста ли очередь; clear очищает её.
 */
public interface Queue<E> {
    void enqueue(E element);
    E element();
    E dequeue();
    int size();
    boolean isEmpty();
    void clear();
}
