package Shop_Project.src.shop.model;

public class Product {

    // Attributes
    private int id;
    private String name;
    private double price;
    private int stock;

    public Product(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public double getPrice() {
        return this.price;
    }

    public int getStock() {
        return this.stock;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + price + " | " + stock;
    }

    public boolean decrease_Stock(int quantity) {
        if (quantity <= this.stock && quantity > 0) {
            stock -= quantity;
            return true;
        } else {
            return false;
        }
    }
}
