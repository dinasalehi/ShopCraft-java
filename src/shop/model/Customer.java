package Shop_Project.src.shop.model;

// CLASS CUSTOMER

public class Customer {

    private int id;
    private String name;
    private String email;
    private String customer_type;
    private double discount;

    private ShoppingCart cart;

    public Customer(int id, String name, String email, String customer_type, double discount) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.customer_type = customer_type;
        this.discount = discount;
        this.cart = new ShoppingCart();

    }

    public void addtocart(Product product, int quantity) {
        boolean result = cart.addProduct(product, quantity);

        if (result) {
            System.out.println("Product added successfully");
        }

        else {
            System.out.println("Not enough stock!");
        }
    }

    public void showcart() {
        cart.showcart();
    }

    public ShoppingCart getCart() {
        return cart;
    }

    public String getName() {
        return name;
    }

    public double getDiscount() {
        return discount;
    }

    public String getCustomerType() {
        return customer_type;
    }

}
