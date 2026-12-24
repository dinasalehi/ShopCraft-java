package shop.manager;

import shop.model.Product;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.*;
import java.util.*;

public class ProductManager {

    private final Path productFile = Paths.get("data", "Products.csv");
    private final Path categoryFile = Paths.get("data", "Categories.csv");

    private final Map<String, Product> productMap = new HashMap<>();
    private final Map<Integer, String> categories = new HashMap<>();
    
    private boolean loaded = false;

    public void loadProducts() {
        loaded = false;
        productMap.clear();
        categories.clear();
        try {
            for (String[] row : readRows(categoryFile)) {
                categories.put(Integer.parseInt(row[0].trim()), row[1].trim());
            }
            for (String[] row : readRows(productFile)) {
                Product p = new Product(
                        Integer.parseInt(row[0].trim()),
                        row[1].trim(),
                        Integer.parseInt(row[2].trim()),
                        new BigDecimal(row[3].trim()),
                        Integer.parseInt(row[4].trim()));
                productMap.put(p.getName().toLowerCase(), p);
            }
            loaded = true;
        } catch (IOException | RuntimeException e) {
            System.out.println("Could not load data: " + e.getMessage());
        }
    }

    private List<String[]> readRows(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path);
        List<String[]> rows = new ArrayList<>();
        for (int i = 1; i < lines.size(); i++) { // skip header
            if (!lines.get(i).trim().isEmpty()) {
                rows.add(lines.get(i).split(","));
            }
        }
        return rows;
    }

    public Product findProduct(String name) {
        return productMap.get(name.trim().toLowerCase());
    }

    private List<Product> sortedProducts() {
        List<Product> list = new ArrayList<>(productMap.values());
        list.sort(Comparator.comparingInt(Product::getId));
        return list;
    }

    public void showProducts() {
        if (productMap.isEmpty()) {
            System.out.println("No products available.");
            return;
        }
        System.out.printf("%-6s%-18s%-13s%-10s%-6s%n",
                "ID", "Name", "Category", "Price", "Stock");
        System.out.println("-----------------------------------------------------");
        for (Product p : sortedProducts()) {
            System.out.printf("%-6d%-18s%-13s%-10.2f%-6d%n", p.getId(), p.getName(),
                    categories.getOrDefault(p.getCategoryId(), "-"),
                    p.getPrice(), p.getStock());
        }
    }

    public boolean addProduct(int id, String name, int categoryId,
                              BigDecimal price, int stock) {
        String cleanName = name.trim();
        String key = cleanName.toLowerCase();
        boolean idExists = productMap.values().stream().anyMatch(p -> p.getId() == id);

        if (!loaded || idExists || productMap.containsKey(key)
                || cleanName.isEmpty() || cleanName.contains(",")
                || !categories.containsKey(categoryId)
                || price.signum() <= 0 || stock < 0) {
            return false;
        }

        productMap.put(key, new Product(id, cleanName, categoryId, price, stock));
        if (!saveProducts()) {
            productMap.remove(key);
            return false;
        }
        return true;
    }

    // call this after stock changes (checkout)
    public boolean saveProducts() {
        if (!loaded) {
            return false;
        }
        List<String> lines = new ArrayList<>();
        lines.add("id,name,category_id,price,stock");
        for (Product p : sortedProducts()) {
            lines.add(p.getId() + "," + p.getName() + "," + p.getCategoryId() + ","
                    + p.getPrice().toPlainString() + "," + p.getStock());
        }
        try {
            Path temp = productFile.resolveSibling("Products.tmp");
            Files.write(temp, lines);
            Files.move(temp, productFile, StandardCopyOption.REPLACE_EXISTING);
            return true;
        } catch (IOException e) {
            System.out.println("Could not save products: " + e.getMessage());
            return false;
        }
    }
}
