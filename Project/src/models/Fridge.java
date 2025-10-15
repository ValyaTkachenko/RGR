package models;

/**
 * Клас "Fridge" — холодильник
 * Додаємо характеристики: об'єм (літри) і наявність морозилки
 */
public class Fridge extends Appliance {
    private int capacity;
    private boolean hasFreezer;

    public Fridge(String name, double price, String brand, int warrantyMonths, double powerConsumption,
                  int capacity, boolean hasFreezer) {
        super(name, price, brand, warrantyMonths, powerConsumption);
        this.capacity = capacity;
        this.hasFreezer = hasFreezer;
    }

    @Override
    public void showInfo() {
        System.out.println("Холодильник: " + getBrand() + " " + getName() +
                " (" + capacity + " л, " + (hasFreezer ? "з морозилкою" : "без морозилки") +
                "), ціна: " + getPrice() + " грн");
    }
}
