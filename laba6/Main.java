import java.util.*;
/**
 * Головний клас програми для демонстрації роботи власної колекції
 * {@link DoublyLinkedList}, яка реалізує інтерфейс List та побудована
 * на основі двозв’язного списку.
 *
 * <p>Програма створює об’єкти типу {@link ElectricalAppliance}
 * (з попередньої лабораторної роботи), додає їх до колекцій,
 * виконує пошук і видалення за індексом, а також демонструє оновлення списку.</p>

 */
public class Main {
    /**
     * Точка входу в програму.
     * Демонструє створення, виведення, пошук і видалення елементів
     * у власній реалізації двозв’язного списку.
     *
     * @param args аргументи командного рядка (не використовуються)
     */

    public static void main(String[] args) {

        // Створюємо декілька електроприладів (класи з лабораторної №5)
        ElectricalAppliance fridge = new Refrigerator("LG", 200, 0.5, 2.0, 2);
        ElectricalAppliance laptop = new Laptop("Asus", 65, 1.0, 3.0, 90);
        ElectricalAppliance microwave = new MicrowaveOven("Samsung", 1500, 5.0, 15.0, true);


        /**
         * Створюємо порожню колекцію типу DoublyLinkedList<ElectricalAppliance>.
         * Послідовно додаємо декілька елементів до неї.
         */
        DoublyLinkedList<ElectricalAppliance> list1 = new DoublyLinkedList<>();
        list1.add(fridge);
        list1.add(laptop);
        list1.add(microwave);
        list1.add(microwave);
        list1.add(fridge);
        list1.add(laptop);

        System.out.println("Колекція 1:");
        int i = 0;
        for (ElectricalAppliance e : list1) {
            System.out.println("[" + i++ + "] " + e);
        }

        /**
         * Створюємо колекцію, яка одразу ініціалізується одним елементом.
         * Використовується конструктор DoublyLinkedList(E element).
         */
        DoublyLinkedList<ElectricalAppliance> list2 = new DoublyLinkedList<>(fridge);

        System.out.println("\nКолекція 2 (з одним елементом):");
        for (ElectricalAppliance e : list2) {
            System.out.println(e);
        }

        /**
         * Створюємо стандартну колекцію ArrayList, додаємо до неї елементи,
         * після чого створюємо власну колекцію DoublyLinkedList на її основі.
         */
        List<ElectricalAppliance> stdList = new ArrayList<>();
        stdList.add(laptop);
        stdList.add(microwave);
        stdList.add(fridge);
        stdList.add(laptop);

        DoublyLinkedList<ElectricalAppliance> list3 = new DoublyLinkedList<>(stdList);

        System.out.println("\nКолекція 3 (з існуючої стандартної):");
        int j = 0;
        for (ElectricalAppliance e : list3) {
            System.out.println("[" + j++ + "] " + e);
        }

        /**
         * Демонструємо видалення другого елемента (індекс 1)
         * з колекції list1. Після видалення список оновлюється.
         */
        list1.remove(1);

        System.out.println("\nПісля видалення другого елемента:");
        int k = 0;
        for (ElectricalAppliance e : list1) {
            System.out.println("[" + k++ + "] " + e);
        }

        /**
         * Пошук елемента в колекції за заданим індексом.
         * Якщо індекс виходить за межі списку — виводиться повідомлення про помилку.
         */
        int validIndex = 10; // приклад невалідного індексу
        System.out.println("\nПошук елемента за індексом " + validIndex + ":");

        if (validIndex >= 0 && validIndex < list1.size()) {
            ElectricalAppliance found = list1.get(validIndex);
            System.out.println(" Знайдено елемент: " + found);
        } else {
            System.out.println(" Помилка: індекс " + validIndex
                    + " виходить за межі списку (0.." + (list1.size() - 1) + ")");
        }

        /**
         * Видаляє елемент за індексом, якщо індекс валідний.
         * Після видалення колекція повторно виводиться у консоль.
         */
        int validRemoveIndex = 0;
        System.out.println("\nВидалення елемента за індексом " + validRemoveIndex + ":");

        if (validRemoveIndex >= 0 && validRemoveIndex < list1.size()) {
            ElectricalAppliance removed = list1.remove(validRemoveIndex);
            System.out.println(" Видалено елемент: " + removed);
            System.out.println(" Колекція після видалення:");

            int n = 0;
            for (ElectricalAppliance e : list1) {
                System.out.println("[" + n++ + "] " + e);
            }
        } else {
            System.out.println(" Помилка: індекс " + validRemoveIndex
                    + " виходить за межі списку (0.." + (list1.size() - 1) + ")");
        }

    }
}
