package shop.test;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import shop.manager.*;
import shop.model.*;
import java.io.*;

public class test_manager {
    static void check(String title,boolean ok){
        System.out.println((ok ? "PASS " : "FAIL: ") + title);
    }

    public static void main(String[] args)  throws IOException{
       testCustomers();
       testProducts();
    }
    static void testCustomers(){
        CustomerManager cm=new CustomerManager();
        Customer customer = new Customer(1, "Olivia Carter",
            "olivia@example.com", "555-0101", "12 Oak Street", 1);
        cm.loadCustomers();

        // Counting number of customers
        check("15 Customers", cm.getCustomerCount() == 15);

       // Finding customer with 1 id
        Customer c=cm.findCustomer(1);
        check("find customer 1", c!=null && c.getName().equals("Olivia Carter"));
            System.out.println(cm.findCustomer(2));

        check("unknown customer", cm.findCustomer(999) == null);
        check("loyal discount", c!=null && cm.getDiscountPercent(c) == 10);

    }
    static void testProducts() throws IOException{
            Path file = Paths.get("data", "Products.csv");
            byte[] backup = Files.readAllBytes(file);
        try{
            ProductManager pm=new ProductManager();
            pm.loadProducts();
            // pm.showProducts();

            Product p=pm.findProduct("Milk");

            // Finding products base on they names
            check("Find product 1",p!=null && p.getId() == 1);
            check("unknown product",pm.findProduct("abc") == null );
            // check(null, false);

            BigDecimal price=new BigDecimal("1.5");

            check("reject duplicate id", !pm.addProduct(1, "Test", 1, price, 20));
            check("reject duplicate name", !pm.addProduct(999, "Milk", 1, price, 20));
            check("reject incorrect category", !pm.addProduct(999, "test", 99, price, 20));
            check("reject negative stock", !pm.addProduct(999, "test", 1, price, -9));
            check("add product", pm.addProduct(999, "test", 1, price, 20));

            ProductManager again=new ProductManager();
            again.loadProducts();
            check("saved to file",again.findProduct("Test")!=null);
            pm.showProducts();
            

        }finally{
            Files.write(file,backup);
        }







    }
}
