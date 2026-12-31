package shop.model;
import java.math.BigDecimal;
import java.util.HashMap;

// CLASS Customer and Shopping cart

public class Customer {

    private final int id;
    private final String name,email,phone,address;
    private final int typeId;
    private final ShoppingCart cart=new ShoppingCart();

    public Customer(int id, String name, String email, String phone, String address ,int typeId ) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.phone=phone;
        this.address=address;
        this.typeId=typeId;
      
    }

    public int getId() { 
        return id; 
    }

    public String getName() { 
        return name;
    }

    public String getEmail() { 
        return email;
     }

    public String getPhone() { 
        return phone;
     }

    public String getAddress() { 
        return address; 
    }

    public int getTypeId() {
        return typeId;
    }

    public ShoppingCart getCart() {
        return cart;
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
    

    @Override
    public String toString() {
        return id + " | " + name + " | " + email + " | "
                + phone + " | " + address + " | " + typeId;
    }
    // CLASS SHOPPINGCART

    public static class ShoppingCart{

        // Key is Product , Value quantity of the product
        private HashMap<Product, Integer> items = new HashMap<>();


        // Add product to the cart
        public boolean addProduct(Product product, int quantity) {

            if (quantity <= 0 || quantity > product.getStock()) {
                return false;
            }

            int currentQuantity = items.getOrDefault(product, 0);

            if (currentQuantity + quantity > product.getStock()) {
                return false;
            }

            items.put(product,currentQuantity + quantity );
            return true;
        }

        // Remove product from the cart

        public void removeProduct(Product product) {
            items.remove(product);
        }

        public boolean updatequantity(Product product, int newQuantity) {

            if (product == null || newQuantity <= 0) {
                return false;
            }
            
            else if (!(items.containsKey(product))) {
                return false;
            }

            else if (newQuantity > product.getStock()) {
                return false;
            }

            items.put(product, newQuantity);
            return true;

        }

    // Show items in the cart
    public void showcart() {

        if(items.isEmpty()){
            System.out.println("The shoppinng cart is empty !");
            return;
        }
        
        System.out.println("\n\nItems in your Shopping Cart");
        System.out.println("_____________________________________");
        for (Product p : items.keySet()) {

            int quantity = items.get(p);

            System.out.println("Product : " + p.getName());
            System.out.println("Price : " + p.getPrice());
            System.out.println("Quantity: " + quantity);

        }
        System.out.println("_____________________________________");

    }

    // Calculating the total price
    public BigDecimal getTotalPrice() {
        BigDecimal total=new BigDecimal(0);
        for (Product p : items.keySet()) {
            BigDecimal quantity=BigDecimal.valueOf(items.get(p));
            p.getPrice();
            total=total.add(quantity.multiply(p.getPrice()));

        }
        return total;

    }

    public HashMap<Product, Integer> getItems() {
        return items;
    }

    public void clear() {
        items.clear();
    }

    }

}





