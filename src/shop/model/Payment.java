package shop.model;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;

import shop.manager.OrderManager;
import shop.manager.ProductManager;

// CLASS PAYMENT

 public class Payment {

    private final Customer customer;

    public Payment(Customer customer) {

        this.customer = customer;
    }

    public BigDecimal calculateTotal() {
        return customer.getCart().getTotalPrice();
     
    }

    public int getDiscountPercent() {
       return switch(customer.getTypeId()){
            case 1 -> 10;
            case 2 -> 5;
            case 3 -> 3;
            case 4 ->2;
            default -> 0;

        };

    }
    public BigDecimal calculateDiscount(BigDecimal total){
        return  total.multiply(BigDecimal.valueOf(getDiscountPercent())).divide(BigDecimal.valueOf(100)).setScale(2,RoundingMode.HALF_UP);
    }

    public boolean pay(ProductManager productmanager,OrderManager ordermanager) {
        HashMap<Product, Integer> items = customer.getCart().getItems();
        if (items.isEmpty()) {
            System.out.println("Cart is Empty");
            return false;
        }
        for(var entry:items.entrySet()){
            if(entry.getValue()>entry.getKey().getStock()){
                System.out.println("Not enough stock "+entry.getKey().getName());
                return false;
            }
        }
        BigDecimal total = calculateTotal();
        BigDecimal discount = calculateDiscount(total);
        BigDecimal finalAmount = total.subtract(discount);

        boolean saved=ordermanager.saveOrder(customer.getId(),items,getDiscountPercent(),finalAmount,"Card");
        if(!saved)
            return false;

        // Show Factor

        System.out.println();
        System.out.println("========== Invoice ==========");
        System.out.println("Customer : " + customer.getName());

        // System.out.println("Type     : " + customer.getCustomerType());
        System.out.println("-----------------------------");
        for (var entry : items.entrySet()) {
            Product p = entry.getKey();
            int qty = entry.getValue();
            System.out.printf("%-15s x%-3d %8.2f%n", p.getName(), qty, p.getPrice().multiply(BigDecimal.valueOf(qty)));
            p.decrease_Stock(qty);
        }
        
        System.out.println("-----------------------------");
        System.out.printf("Total    : %.2f%n", total);
        System.out.printf("Discount : -%.2f (%.0f%%)%n", discount,getDiscountPercent());
        System.out.printf("To pay   : %.2f%n", finalAmount);
        System.out.println("=============================");

        if(!productmanager.saveProducts()){
            System.out.println("Warning : stock was not saved.");
        }


        customer.getCart().clear();
        return true;

    }

}
