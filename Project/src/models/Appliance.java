package models;

/**
 * Клас "Appliance" — це загальний клас для побутової техніки
 * Він наслідує Product
 */
public class Appliance extends Product {
    private int warrantyMonths;        // гарантія у місяцях
    private double powerConsumption;   // споживання електроенергії

    // Конструктор для створення техніки
    public Appliance(String name, double price, String brand, int warrantyMonths, double powerConsumption) {
        super(name, price, brand); // викликаємо конструктор із батьківського класу Product
        this.warrantyMonths = warrantyMonths;
        this.powerConsumption = powerConsumption;
    }

    public int getWarrantyMonths() { return warrantyMonths; }
    public double getPowerConsumption() { return powerConsumption; }

    // Перевизначення (override) методу showInfo() — приклад поліморфізму
    @Override
    public void showInfo() {
        System.out.println(getBrand() + " " + getName() +
                " — ціна: " + getPrice() + " грн, гарантія: " + warrantyMonths + " міс.");
    }
}
