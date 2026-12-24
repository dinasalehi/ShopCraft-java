package Shop_Project.src.shop.manager;

import Shop_Project.src.shop.model.Product;
import java.io.*;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// CLASS PRODUCT_MANAGER
public class ProductManager {

    private String file = "Shop_Project\\data\\Products.csv";
    private HashMap<String, Product> productMap;

    public ProductManager() {

        productMap = new HashMap<>();

    }

    // load Data from csv file

    public void loadProducts() {

        BufferedReader reader = null;
        String line;
        boolean first_line = true;

        try {
            reader = new BufferedReader(new FileReader(file));
            while ((line = reader.readLine()) != null) {

                if (first_line) {
                    first_line = false;
                    continue;
                }
                if(line.trim().isEmpty()){
                    continue;
                }

                String[] row = line.split(",");

                int id = Integer.parseInt(row[0].trim());
                String name = row[1].trim();
                Double price = Double.parseDouble(row[2].trim());
                int stock = Integer.parseInt(row[3].trim());

                Product p = new Product(id, name, price, stock);
                productMap.put(name.toLowerCase(), p);

            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (reader != null) {
                    reader.close();

                }

            } catch (IOException e) {
                e.printStackTrace();

            }

        }

    }

    // find product information

    public Product findProduct(String name) {

        return productMap.get(name.toLowerCase());
    }

    // show products

    public void showProducts() {
        if (productMap.isEmpty()) {
            System.out.println("No products available. ");
            return;

        }
        List<Product> sorted = new ArrayList<>(productMap.values());
        sorted.sort(Comparator.comparingInt(Product::getId));

        System.out.printf("%-8s%-15s%-10s%-8s%n", "ID", "Name", "Price", "Stock");
        System.out.println("----------------------------------------");
        for (Product p : sorted) {

            System.out.printf("%-8d%-15s%-10.2f%-8d%n", p.getId(), p.getName(), p.getPrice(), p.getStock());

        }

    }

    // add new product into csv file

    public boolean addProduct(int id, String name, double price, int stock) {

        String key = name.toLowerCase();

        if (productMap.containsKey(key)) {
            return false;
        }

        Product p = new Product(id, name, price, stock);
        productMap.put(key, p);
        savetofile(p);
        return true;

    }

    // save all of the changes in csv file

    public void savetofile(Product p) {
        try (BufferedWriter writter = new BufferedWriter(new FileWriter(file, true))) {
            writter.newLine();
            writter.write(p.getId() + "," + p.getName() + "," + p.getPrice() + "," + p.getStock());

        } catch (IOException e) {

            e.printStackTrace();

        }
        {

        }

    }
}
