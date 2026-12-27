package shop.test;
import shop.manager.OrderManager;
import shop.manager.ProductManager;
import shop.model.Customer;
import shop.model.Payment;
import shop.model.Product;

import java.math.BigDecimal;


public class test_payment {

    static void check(String title,boolean ok){
        System.out.println((ok ? "PASS " : "FAIL: ") + title);
    }

    public static void main(String[] args) {

        Customer customer = new Customer(1, "Olivia Carter",
            "olivia@example.com", "555-0101", "12 Oak Street", 1);

        Product Milk = new Product(1, "Milk", 1, new BigDecimal("2.5"), 40);
        Product Cheese = new Product(2, "Cheese", 1, new BigDecimal("5.75"), 25);

        customer.addtocart(Cheese, 2);
        customer.addtocart(Milk, 2);

        Payment payment=new Payment(customer);

        BigDecimal total=payment.calculateTotal();
        BigDecimal discount=payment.calculateDiscount(total);
        Customer customer2=new Customer(2, "Noah Bennett",
        "noah@example.com", "555-0102", "45 Pine Avenue", 1);

        Payment emptypayment=new Payment(customer2);
        
        check("total after adding", total.compareTo(BigDecimal.valueOf(16.50)) == 0);
        check("emptycart", !emptypayment.pay(new ProductManager(),new OrderManager()));
        check("Discount percent",payment.getDiscountPercent() == 10);
        check("Discount amount",discount.compareTo(BigDecimal.valueOf(1.65))==0);
        check("Final Amount", total.subtract(discount).compareTo(BigDecimal.valueOf(14.85)) == 0);

        
    }
    
}
