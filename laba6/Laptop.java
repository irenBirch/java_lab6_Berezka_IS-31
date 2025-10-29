public class Laptop extends ElectricalAppliance {
    private int batteryLevel; // Рівень заряду батареї (0-100)

    public Laptop(String name, int powerConsumptionW, double minEMIRadiation, double maxEMIRadiation, int batteryLevel) {
        super(name, powerConsumptionW, minEMIRadiation, maxEMIRadiation);
        if (batteryLevel < 0 || batteryLevel > 100) {
            throw new IllegalArgumentException("Рівень батареї повинен бути між 0 і 100.");
        }
        this.batteryLevel = batteryLevel;
    }

    @Override
    public void performAction() {
        if (isPluggedIn()) {
            System.out.println(getName() + " працює і заряджається (Батарея: " + batteryLevel + "%).");
        } else {
            System.out.println(getName() + " працює від батареї (Батарея: " + batteryLevel + "%).");
        }
    }

    // Специфічний метод для нащадка
    public void charge() {
        if (isPluggedIn() && batteryLevel < 100) {
            batteryLevel = 100;
            System.out.println(getName() + " повністю заряджено.");
        } else if (!isPluggedIn()) {
            System.out.println(getName() + " не підключений до мережі для зарядки.");
        }
    }
}
