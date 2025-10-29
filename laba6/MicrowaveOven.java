public class MicrowaveOven extends ElectricalAppliance {
    private boolean hasGrill;

    public MicrowaveOven(String name, int powerConsumptionW, double minEMIRadiation, double maxEMIRadiation, boolean hasGrill) {
        // Виклик конструктора базового класу
        super(name, powerConsumptionW, minEMIRadiation, maxEMIRadiation);
        this.hasGrill = hasGrill;
    }

    @Override
    public void performAction() {
        if (isPluggedIn()) {
            System.out.println(getName() + " розігріває їжу.");
        } else {
            System.out.println(getName() + " не може розігрівати їжу, оскільки вимкнена.");
        }
    }

    public boolean isHasGrill() { return hasGrill; }

    @Override
    public String toString() {
        return String.format("Мікрохвильова піч - %s (Гриль: %b) [Потужність: %d W, Ввімкнено: %b]",
                getName(), hasGrill, getPowerConsumptionW(), isPluggedIn());
    }
}