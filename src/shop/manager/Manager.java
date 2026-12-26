package shop.manager;
import java.util.Scanner;
import shop.model.Customer;
import shop.model.Product;
import shop.model.Payment;
import shop.Shop;

public class Manager {

     public static void showMenu() {

        System.out.println();
        System.out.println("===== Shop Menu =====");
        System.out.println("1. Show all products");
        System.out.println("2. Search for a product");
        System.out.println("3.Cart");
        System.out.println("4. Checkout (pay)");
        System.out.println("5. Exit");
        System.out.print("Choose an option: ");

    }
    public static void cartMenu(Scanner input, Shop shop, Customer customer) {
        
        Product product = null;
        String p_name;

        boolean running = true;
        while (running) {

            System.out.println();
            System.out.println("===== Cart =====");
            System.out.println("1. Add product");
            System.out.println("2. Remove product");
            System.out.println("3. View cart");
            System.out.println("4. Back");
            System.out.print("Choose an option: ");

            shop.loadData();

            String option = input.nextLine().trim();

            switch (option) {

                case "1":
                    System.out.print("Enter product name: ");
                    p_name = input.nextLine().trim();

                    if (p_name.isEmpty()) {
                        System.out.println("Please enter the product name!");
                        break;
                    }

                    product = shop.findProduct(p_name);

                    if (product == null) {
                        System.out.println("Product \"" + p_name + "\" was not found.");
                        break;
                    }

                    try {
                        System.out.print("Enter quantity: ");
                        int quantity = Integer.parseInt(input.nextLine().trim());
                        customer.addtocart(product, quantity);

                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid number.");
                    }

                    break;

                case "2":
                    System.out.print("Enter product name: ");
                    p_name = input.nextLine().trim();

                    if (p_name.isEmpty()) {
                        System.out.println("Please enter the product name!");
                        break;
                    }

                    product = shop.findProduct(p_name);

                    if (product == null && !(customer.getCart().getItems().containsKey(product))) {
                        System.out.println(" This Product \"" + p_name + "\" is not in your cart");
                        break;
                    }

                    else {
                        customer.getCart().removeProduct(product);
                        System.out.println("Product remove from cart!");
                        break;

                    }
                    case "3":
                        customer.showcart();
                        break;
                    
                    case "4":
                        running=false;
                        break;

                default:
                    System.out.println("Invalid input ,try again !");
                    break;
            }

        }

    }
    public static boolean chooseOption(Scanner input) {
        while (true) {

            System.out.println();
            System.out.println("1. Show menu");
            System.out.println("2. Exit");
            System.out.print("Choose an option: ");

            String answer = input.nextLine().trim();
            if (answer.equals("1")) {
                showMenu();
                return true;

            }
            return false;

        }

    }

    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
        Shop shop = new Shop();
        Customer customer = null;

        shop.loadData();

        System.out.println("=================================");
        System.out.println("   Welcome to our Shop!");
        System.out.println("=================================");

        while (customer == null) {
            System.out.println("Enter your customer ID: ");
            try {
                int id = input.nextInt();
                customer = shop.findCustomer(id);
                if (customer == null) {
                    System.out.println("Customer not found");
                }

            }

            catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }

        }
        System.out.println("Hello " + customer.getName() + " ! ");

        showMenu();

        boolean running = true;
        while (running) {


            int option;
            try {
                option = Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (option) {

                case 1:
                    shop.showProducts();
                    break;

                case 2:

                    System.out.println("Enter product name: ");
                    String p_name = input.nextLine();

                    if (p_name.isEmpty()) {
                        System.out.println("Please enter the product name !");
                        break;
                    }
                    Product found = shop.findProduct(p_name);

                    if (found != null) {
                        System.out.println();
                        System.out.printf("%-8s%-15s%-10s%-8s%n", "ID", "Name", "Price", "Stock");
                        System.out.println("----------------------------------------");
                        System.out.printf("%-8d%-15s%-10.2f%-8d%n",
                                found.getId(), found.getName(), found.getPrice(), found.getStock());
                    }

                    else {
                        System.out.println("Product \"" + p_name + "\" was not found.");
                    }
                    System.out.println("");
                    break;

                case 3:
                    cartMenu(input, shop, customer);
                    break;

                case 4:
                    new Payment(customer).pay();
                    break;

        
                case 5:
                    running = false;
                    System.out.println("Thank you for shopping with us. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option, try again.");


            }
            if(running &&  option>=1 && option<=5){
                if(!(chooseOption(input))){
                    running=false;
                    System.out.println("Thank you for shopping with us , Goodbye! ");
             
                }
                
            }

        }
        input.close();



    }
           
    
}
