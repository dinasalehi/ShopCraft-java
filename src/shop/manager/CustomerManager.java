package shop.manager;

import shop.model.Customer;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class CustomerManager {

    private final Path customerFile = Paths.get("data", "Customers.csv");
    private final Path typeFile = Paths.get("data", "CustomerTypes.csv");

    private final Map<Integer, Customer> customerMap = new HashMap<>();
    private final Map<Integer, Integer> discounts = new HashMap<>();

    public void loadCustomers() {
        customerMap.clear();
        discounts.clear();
        try {
            for (String[] row : readRows(typeFile)) {
                discounts.put(Integer.parseInt(row[0].trim()),
                        Integer.parseInt(row[2].trim()));
            }
            for (String[] row : readRows(customerFile)) {
                Customer c = new Customer(
                        Integer.parseInt(row[0].trim()),
                        row[1].trim(),
                        row[2].trim(),
                        row[3].trim(),
                        row[4].trim(),
                        Integer.parseInt(row[5].trim()));
                customerMap.put(c.getId(), c);
            }
        } catch (IOException | RuntimeException e) {
            System.out.println("Could not load customers: " + e.getMessage());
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

    public Customer findCustomer(int id) {
        return customerMap.get(id);
    }

    public int getCustomerCount() {
        return customerMap.size();
    }

    public int getDiscountPercent(Customer customer) {
        return discounts.getOrDefault(customer.getTypeId(), 0);
    }
}