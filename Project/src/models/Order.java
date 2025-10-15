package models;

import java.util.ArrayList;
import java.util.List;

/**
 * Клас "Order" — замовлення покупця
 * Містить список товарів, покупця і метод для підрахунку загальної суми
 */
public class Order {
    private Customer customer;          // покупець
    private List<Product> products = new ArrayList<>(); // товари у замовленні

    public Order(Customer customer) {
        this.customer = customer;
    }

    // Додаємо товар у замовлення
    public void addProduct(Product product) {
        products.add(product);
    }

    // Показуємо все замовлення
    public void showOrderDetails() {
        System.out.println("\nЗамовлення для " + customer.getName() + ":");
        double total = 0;

        // Проходимо по всіх товарах і виводимо їх інформацію
        for (Product p : products) {
            p.showInfo();
            total += p.getPrice(); // додаємо ціну до загальної суми
        }

        System.out.println("Загальна сума: " + total + " грн");
    }
}

