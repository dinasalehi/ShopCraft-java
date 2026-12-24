package shop.model;
import java.math.BigDecimal;;

public class Product {

    // Attributes
    private final int id;
    private final String name;
    private final int category_id;
    private final BigDecimal price;
    private int stock;

    public Product(int id, String name,int category_id, BigDecimal price, int stock) {
        this.id = id;
        this.name = name;
        this.category_id=category_id;
        this.price = price;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
    public int getCategoryId(){
        return category_id;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

  

    public boolean decrease_Stock(int quantity) {
        if (quantity <= 0 && quantity > stock){
            return false;

        } 
        stock -= quantity;
        return true;
        
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + price + " | " + stock;
    }
    


}