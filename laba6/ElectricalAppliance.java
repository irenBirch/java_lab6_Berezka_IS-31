/**
 * Абстрактний базовий клас, що представляє загальний електроприлад.
 * Демонструє успадкування та поліморфізм.
 */
public abstract class ElectricalAppliance {
    // Основні поля для всіх електроприладів
    private String name;
    private int powerConsumptionW; // Споживана потужність у Ватах
    private boolean isPluggedIn; // Чи увімкнено в розетку
    private double minEMIRadiation; // Мінімальне електромагнітне випромінювання (умовні одиниці)
    private double maxEMIRadiation; // Максимальне електромагнітне випромінювання (умовні одиниці)

    /**
     * Конструктор для ElectricalAppliance.
     * @param name Назва приладу.
     * @param powerConsumptionW Потужність у Ватах.
     * @param minEMIRadiation Мінімальне електромагнітне випромінювання.
     * @param maxEMIRadiation Максимальне електромагнітне випромінювання.
     * @throws IllegalArgumentException якщо потужність або випромінювання від'ємні.
     */
    public ElectricalAppliance(String name, int powerConsumptionW, double minEMIRadiation, double maxEMIRadiation) {
        if (powerConsumptionW < 0 || minEMIRadiation < 0 || maxEMIRadiation < 0) {
            throw new IllegalArgumentException("Потужність або випромінювання не можуть бути від'ємними.");
        }
        this.name = name;
        this.powerConsumptionW = powerConsumptionW;
        this.isPluggedIn = false; // За замовчуванням вимкнено
        this.minEMIRadiation = minEMIRadiation;
        this.maxEMIRadiation = maxEMIRadiation;
    }

    /**
     * Метод для вмикання приладу в розетку.
     * Використовується для демонстрації поліморфізму (однаковий інтерфейс).
     */
    public void plugIn() {
        if (!isPluggedIn) {
            this.isPluggedIn = true;
            System.out.println(name + " увімкнено в розетку.");
        } else {
            System.out.println(name + " вже увімкнено.");
        }
    }

    /**
     * Метод для вимикання приладу з розетки.
     */
    public void plugOut() {
        if (isPluggedIn) {
            this.isPluggedIn = false;
            System.out.println(name + " вимкнено з розетки.");
        } else {
            System.out.println(name + " вже вимкнено.");
        }
    }

    /**
     * Абстрактний метод, що описує специфічну дію приладу.
     * Вимагає реалізації у класах-нащадках (поліморфізм).
     */
    public abstract void performAction();

    // Геттери для доступу до полів
    public String getName() { return name; }
    public int getPowerConsumptionW() { return powerConsumptionW; }
    public boolean isPluggedIn() { return isPluggedIn; }
    public double getMinEMIRadiation() { return minEMIRadiation; }
    public double getMaxEMIRadiation() { return maxEMIRadiation; }

    /**
     * Перевизначення toString() для детального опису об'єкта.
     */
    @Override
    public String toString() {
        return String.format("%s [Потужність: %d W, Ввімкнено: %b, ЕМІ: %.1f-%.1f]",
                name, powerConsumptionW, isPluggedIn, minEMIRadiation, maxEMIRadiation);
    }
}