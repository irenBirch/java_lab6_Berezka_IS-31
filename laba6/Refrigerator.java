public class Refrigerator extends ElectricalAppliance {
    private int numberOfCameras;

    public Refrigerator(String name, int powerConsumptionW, double minEMIRadiation, double maxEMIRadiation, int numberOfCameras) {
        super(name, powerConsumptionW, minEMIRadiation, maxEMIRadiation);
        if (numberOfCameras < 1) {
            throw new IllegalArgumentException("Холодильник повинен мати принаймні одну камеру.");
        }
        this.numberOfCameras = numberOfCameras;
    }

    @Override
    public void performAction() {
        if (isPluggedIn()) {
            System.out.println(getName() + " підтримує низьку температуру.");
        } else {
            System.out.println(getName() + " розморожується.");
        }
    }

    @Override
    public void plugIn() {
        super.plugIn(); // Виклик методу батьківського класу
        System.out.println("Холодильник почав охолодження.");
    }
}