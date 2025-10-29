import java.util.*;

/**
 * Узагальнений клас {@code DoublyLinkedList} реалізує інтерфейс {@link List}
 * на основі власної двозв’язної структури даних.
 *
 * <p>Клас демонструє роботу з колекціями в Java:
 * підтримує додавання, видалення, отримання елементів за індексом,
 * а також ітерацію по елементах за допомогою {@link Iterator}.</p>
 *
 */
public class DoublyLinkedList<E> implements List<E> {

    /**
     * Внутрішній клас {@code Node} описує вузол двозв’язного списку.
     * Кожен вузол зберігає дані типу {@code E},
     * а також посилання на попередній і наступний вузол.
     *
     * @param <E> тип даних у вузлі
     */
    private static class Node<E> {
        /** Дані, що зберігаються у вузлі. */
        E data;

        /** Посилання на попередній вузол. */
        Node<E> prev;

        /** Посилання на наступний вузол. */
        Node<E> next;

        /**
         * Конструктор вузла.
         *
         * @param data об’єкт, який потрібно зберегти у вузлі
         */
        Node(E data) {
            this.data = data;
        }
    }

    /** Посилання на перший вузол списку. */
    private Node<E> head;

    /** Посилання на останній вузол списку. */
    private Node<E> tail;

    /** Поточна кількість елементів у списку. */
    private int size;

    //КОНСТРУКТОРИ

    /** Порожній конструктор — створює порожній двозв’язний список. */
    public DoublyLinkedList() {}

    /**
     * Конструктор, який створює список з одним елементом.
     *
     * @param element початковий елемент для додавання
     */
    public DoublyLinkedList(E element) {
        add(element);
    }

    /**
     * Конструктор, який створює список на основі стандартної колекції.
     *
     * @param collection колекція елементів для копіювання у новий список
     */
    public DoublyLinkedList(Collection<? extends E> collection) {
        addAll(collection);
    }

    // ОСНОВНІ МЕТОДИ ІНТЕРФЕЙСУ List

    /**
     * Додає новий елемент у кінець списку.
     *
     * @param e елемент для додавання
     * @return {@code true}, якщо елемент успішно додано
     */
    @Override
    public boolean add(E e) {
        Node<E> newNode = new Node<>(e);

        // Якщо список порожній — створюємо перший вузол
        if (head == null) {
            head = tail = newNode;
        } else {
            // Інакше додаємо елемент у кінець
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
        return true;
    }

    /**
     * Повертає елемент за заданим індексом.
     *
     * @param index індекс елемента
     * @return елемент, що знаходиться за цим індексом
     * @throws IndexOutOfBoundsException якщо індекс недійсний
     */
    @Override
    public E get(int index) {
        checkIndex(index);
        return getNode(index).data;
    }

    /**
     * Видаляє елемент за вказаним індексом.
     *
     * @param index індекс елемента для видалення
     * @return видалений елемент
     * @throws IndexOutOfBoundsException якщо індекс недійсний
     */
    @Override
    public E remove(int index) {
        checkIndex(index);
        Node<E> node = getNode(index);

        // Перепідключення вузлів
        if (node.prev != null) node.prev.next = node.next;
        else head = node.next;

        if (node.next != null) node.next.prev = node.prev;
        else tail = node.prev;

        size--;
        return node.data;
    }

    /**
     * Повертає поточний розмір списку.
     *
     * @return кількість елементів
     */
    @Override
    public int size() {
        return size;
    }

    // ДОПОМІЖНІ МЕТОДИ

    /**
     * Повертає вузол за заданим індексом.
     *
     * @param index індекс вузла
     * @return знайдений вузол
     */
    private Node<E> getNode(int index) {
        Node<E> current;

        // Оптимізація: якщо індекс ближче до початку — рухаємося з head,
        // якщо до кінця — з tail.
        if (index < size / 2) {
            current = head;
            for (int i = 0; i < index; i++) current = current.next;
        } else {
            current = tail;
            for (int i = size - 1; i > index; i--) current = current.prev;
        }
        return current;
    }

    /**
     * Перевіряє коректність індексу.
     *
     * @param index індекс для перевірки
     * @throws IndexOutOfBoundsException якщо індекс виходить за межі списку
     */
    private void checkIndex(int index) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException("Невірний індекс: " + index);
    }

    // ІНШІ МЕТОДИ ІНТЕРФЕЙСУ List

    /**
     * Повертає ітератор для проходження по елементах списку.
     *
     * @return об’єкт {@link Iterator}
     */
    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            Node<E> current = head;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public E next() {
                E data = current.data;
                current = current.next;
                return data;
            }
        };
    }

    /** Перевіряє, чи порожній список. */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    /** Очищає список. */
    @Override
    public void clear() {
        head = tail = null;
        size = 0;
    }

    /**
     * Перевіряє, чи містить список вказаний елемент.
     *
     * @param o шуканий об’єкт
     * @return {@code true}, якщо знайдено
     */
    @Override
    public boolean contains(Object o) {
        for (E e : this)
            if (Objects.equals(e, o))
                return true;
        return false;
    }

    //  НЕ РЕАЛІЗОВАНІ МЕТОДИ (Це дозволяє класу компілюватися)
    @Override public void add(int index, E element) { throw new UnsupportedOperationException(); }
    @Override public boolean remove(Object o) { throw new UnsupportedOperationException(); }
    @Override public boolean addAll(Collection<? extends E> c) { for(E e:c)add(e); return !c.isEmpty(); }
    @Override public boolean addAll(int index, Collection<? extends E> c) { throw new UnsupportedOperationException(); }
    @Override public E set(int index, E element) { throw new UnsupportedOperationException(); }
    @Override public int indexOf(Object o) { int i=0; for(E e:this){if(Objects.equals(e,o)) return i; i++;} return -1; }
    @Override public int lastIndexOf(Object o) { throw new UnsupportedOperationException(); }
    @Override public ListIterator<E> listIterator() { throw new UnsupportedOperationException(); }
    @Override public ListIterator<E> listIterator(int index) { throw new UnsupportedOperationException(); }
    @Override public List<E> subList(int fromIndex, int toIndex) { throw new UnsupportedOperationException(); }
    @Override public Object[] toArray() { Object[] arr=new Object[size]; int i=0; for(E e:this) arr[i++]=e; return arr; }
    @Override public <T> T[] toArray(T[] a) { throw new UnsupportedOperationException(); }
    @Override public boolean containsAll(Collection<?> c) { throw new UnsupportedOperationException(); }
    @Override public boolean removeAll(Collection<?> c) { throw new UnsupportedOperationException(); }
    @Override public boolean retainAll(Collection<?> c) { throw new UnsupportedOperationException(); }
}
