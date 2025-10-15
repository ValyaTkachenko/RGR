package models;

/**
 * Абстрактний клас "Product" — усі товари магазину наслідують його
 * Це приклад абстракції — описуємо спільні властивості для всіх товарів
 */
public abstract class Product {
    // Поля класу — загальні характеристики товару
    private String name;
    private double price;
    private String brand;

    // Конструктор — створює новий товар із заданими параметрами
    public Product(String name, double price, String brand) {
        this.name = name;
        this.price = price;
        this.brand = brand;
    }

    // Гетери — приклад інкапсуляції
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getBrand() { return brand; }

    // Сетер
    public void setPrice(double price) {
        if (price > 0)
            this.price = price;
    }

    // Абстрактний метод — кожен товар має власне відображення інформації
    public abstract void showInfo();
}
