import models.*;

public class Main {
    public static void main(String[] args) {
        // Створюємо покупця
        Customer customer = new Customer("Валентина Ткаченко", "+380971147255");

        // Створюємо нове замовлення для покупця
        Order order = new Order(customer);

        // Створюємо товари
        Product tv = new TV("UE55U8000FUXUA", 22499, "Samsung", 24, 120, 55, "4K");
        Product fridge = new Fridge("WHK 25364 XBR4U", 21499, "Whirlpool", 36, 200, 350, true);
        Product washer = new WashingMachine("WW70FG3M05AWLF", 14999, "Samsung", 24, 180, 8, 1200);

        // Додаємо товари до замовлення
        order.addProduct(tv);
        order.addProduct(fridge);
        order.addProduct(washer);

        // Виводимо все замовлення на екран
        System.out.println("\nМагазин з продажу техніки для дому");
        order.showOrderDetails();
        System.out.println("Дякуємо за покупку!");
    }
}
