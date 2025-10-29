import java.util.Arrays;
import java.util.Comparator;
import java.util.InputMismatchException;

/**
 * Клас-контейнер, що представляє квартиру з електроприладами.
 * Виконує дії, визначені варіантом: підрахунок потужності, сортування, пошук.
 */
public class Apartment {
    // Масив об'єктів (використання поліморфізму: зберігаємо нащадків як базовий тип)
    private ElectricalAppliance[] appliances;
    private int count; // Фактична кількість приладів

    /**
     * Конструктор для Apartment.
     * @param capacity Максимальна кількість приладів у квартирі.
     * @throws IllegalArgumentException якщо capacity від'ємна.
     */
    public Apartment(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Розмір квартири не може бути від'ємним.");
        }
        this.appliances = new ElectricalAppliance[capacity];
        this.count = 0;
    }

    /**
     * Додає прилад до квартири.
     * @param appliance Об'єкт ElectricalAppliance.
     * @throws IllegalStateException якщо масив переповнений.
     */
    public void addAppliance(ElectricalAppliance appliance) throws IllegalStateException {
        if (count >= appliances.length) {
            // Обробка виключної ситуації: переповнення масиву
            throw new IllegalStateException("Квартира заповнена, не можна додати більше приладів.");
        }
        if (appliance == null) {
            // Обробка виключної ситуації: спроба додати null
            throw new NullPointerException("Спроба додати порожній прилад (null).");
        }
        appliances[count++] = appliance;
        System.out.println("Додано: " + appliance.getName());
    }

    /**
     * Підраховує загальну споживану потужність увімкнених приладів.
     * @return Загальна потужність у Ватах.
     */
    public int calculateTotalPowerConsumption() {
        int totalPower = 0;
        System.out.println("\n*** Підрахунок споживаної потужності ***");
        // Поліморфізм: ітерація по базовому типу, але виклик методу конкретного об'єкта
        for (int i = 0; i < count; i++) {
            if (appliances[i].isPluggedIn()) {
                totalPower += appliances[i].getPowerConsumptionW();
                System.out.println(appliances[i].getName() + " увімкнено: " + appliances[i].getPowerConsumptionW() + " W");
            }
        }
        System.out.println("Загальна потужність увімкнених приладів: " + totalPower + " W.");
        return totalPower;
    }

    /**
     * Сортує прилади на основі споживаної потужності (за зростанням).
     * Демонструє використання Comparator та Arrays.sort.
     */
    public void sortAppliancesByPower() {
        // Використання Arrays.sort з Comparator для сортування підмножини масиву
        Arrays.sort(appliances, 0, count, Comparator.comparingInt(ElectricalAppliance::getPowerConsumptionW));
        System.out.println("\n*** Сортування приладів за потужністю (за зростанням) ***");
        for (int i = 0; i < count; i++) {
            System.out.println(appliances[i]);
        }
    }

    /**
     * Знаходить прилади, що відповідають заданому діапазону електромагнітного випромінювання (ЕМІ).
     * @param minTargetEMI Мінімальне ЕМІ для пошуку.
     * @param maxTargetEMI Максимальне ЕМІ для пошуку.
     * @return Масив приладів, що відповідають критерію.
     * @throws InputMismatchException якщо діапазон недійсний.
     */
    public ElectricalAppliance[] findApplianceByEMIRange(double minTargetEMI, double maxTargetEMI) throws InputMismatchException {
        if (minTargetEMI < 0 || maxTargetEMI < 0 || minTargetEMI > maxTargetEMI) {
            // Обробка виключної ситуації: недійсний діапазон
            throw new InputMismatchException("Недійсний діапазон ЕМІ: мінімальне повинно бути менше максимального і невід'ємним.");
        }

        System.out.printf("\n*** Пошук приладів у діапазоні ЕМІ %.1f - %.1f ***\n", minTargetEMI, maxTargetEMI);

        // Використовуємо тимчасовий список для зберігання результатів
        ElectricalAppliance[] found = new ElectricalAppliance[count];
        int foundCount = 0;

        for (int i = 0; i < count; i++) {
            // Перевірка, чи діапазон приладу перетинається із заданим діапазоном пошуку
            if (appliances[i].getMaxEMIRadiation() >= minTargetEMI && appliances[i].getMinEMIRadiation() <= maxTargetEMI) {
                found[foundCount++] = appliances[i];
            }
        }

        // Повернення масиву правильного розміру
        return Arrays.copyOf(found, foundCount);
    }
}