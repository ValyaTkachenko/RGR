package models;

/**
 * Клас "WashingMachine" — пральна машина
 * Має параметри: максимальне завантаження та швидкість віджиму
 */
public class WashingMachine extends Appliance {
    private int loadCapacity; // кг
    private int spinSpeed;    // обертів за хвилину

    public WashingMachine(String name, double price, String brand, int warrantyMonths, double powerConsumption,
                          int loadCapacity, int spinSpeed) {
        super(name, price, brand, warrantyMonths, powerConsumption);
        this.loadCapacity = loadCapacity;
        this.spinSpeed = spinSpeed;
    }

    @Override
    public void showInfo() {
        System.out.println("Пральна машина: " + getBrand() + " " + getName() +
                " (" + loadCapacity + " кг, " + spinSpeed + " об/хв), ціна: " + getPrice() + " грн");
    }
}
