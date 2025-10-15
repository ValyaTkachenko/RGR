package models;

/**
 * Клас "TV" — телевізор, наслідує Appliance
 * Має додаткові властивості: розмір екрана та роздільна здатність
 */
public class TV extends Appliance {
    private int screenSize;
    private String resolution;

    public TV(String name, double price, String brand, int warrantyMonths, double powerConsumption,
              int screenSize, String resolution) {
        super(name, price, brand, warrantyMonths, powerConsumption);
        this.screenSize = screenSize;
        this.resolution = resolution;
    }

    @Override
    public void showInfo() {
        System.out.println("Телевізор: " + getBrand() + " " + getName() +
                " (" + screenSize + "\" " + resolution + "), ціна: " + getPrice() + " грн");
    }
}

