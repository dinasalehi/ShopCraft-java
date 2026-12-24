package shop.model;

// CLASS CUSTOMER

public class Customer {

    private final int id;
    private final String name;
    private final String email;
    private final String phone;
    private final String address;
    private final int typeId;
    // private final double discount;

    private ShoppingCart cart;

    public Customer(int id, String name, String email, String phone, String address ,int typeId ) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.phone=phone;
        this.address=address;
        this.typeId=typeId;
      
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
     public ShoppingCart getCart() {
        return cart;
    }
    public void showcart() {
        cart.showcart();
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

    @Override
    public String toString() {
        return id + " | " + name + " | " + email + " | "
                + phone + " | " + address + " | " + typeId;
    }

}
